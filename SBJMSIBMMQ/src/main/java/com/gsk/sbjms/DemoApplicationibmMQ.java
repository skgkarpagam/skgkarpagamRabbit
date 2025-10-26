package com.gsk.sbjms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;

import com.ibm.msg.client.wmq.WMQConstants;

import java.io.IOException;
import java.util.Hashtable;

import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import com.ibm.mq.*;
import com.ibm.mq.constants.MQConstants;



@Configuration
@EnableJms
public class DemoApplicationibmMQ {
    @Bean    
    public String putMsgOnQueue(String message)  {
        // Replace with your actual JMS provider implementation
    	Hashtable<String, Object> props = new Hashtable<String, Object>();
    	String QMANAGER = "MYQM01";
    	String QUEUE = "MYQUEUE";
    	props.put(MQConstants.CHANNEL_PROPERTY, "CLIENTS");
    	props.put(MQConstants.PORT_PROPERTY, 1414);
    	props.put(MQConstants.HOST_NAME_PROPERTY, "mymqhost");
    	
    	MQQueueManager qMgr = null;
    	MQAsyncStatus asyncStatus = null;
		try {
			qMgr = new MQQueueManager(QMANAGER, props);	
			System.out.println("writing message before qMgr "+qMgr);
			int openOptions = MQConstants.MQOO_OUTPUT;
			MQQueue queue = null;		
			queue = qMgr.accessQueue(QUEUE, openOptions);		
			MQPutMessageOptions pmo = new MQPutMessageOptions();
			pmo.options = MQConstants.MQPMO_ASYNC_RESPONSE;
			MQMessage mqMessage = new MQMessage();	
			System.out.println("writing message before q "+message);
			mqMessage.writeString(message);   	
			queue.put(mqMessage, pmo);    	
			queue.close();
			asyncStatus = qMgr.getAsyncStatus();
			
		} catch (MQException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return asyncStatus.toString();    	
    }
    
    @Bean    
    public String getMsgOnQueue() {
        // Replace with your actual JMS provider implementation
    	Hashtable<String, Object> props = new Hashtable<String, Object>();
    	String QMANAGER = "MYQM01";
    	String QUEUE = "MYQUEUE";
    	props.put(MQConstants.CHANNEL_PROPERTY, "CLIENTS");
    	props.put(MQConstants.PORT_PROPERTY, 1414);
    	props.put(MQConstants.HOST_NAME_PROPERTY, "mymqhost");
    	
    	MQQueueManager qMgr = null;
    	String lmmessage = "";
    	try {
    	qMgr = new MQQueueManager(QMANAGER, props);
    	System.out.println("reading message qMgr "+qMgr);
    	int openOptions = MQConstants.MQOO_INPUT_SHARED;
    	MQQueue queue = qMgr.accessQueue(QUEUE, openOptions);
    	MQGetMessageOptions gmo = new MQGetMessageOptions();
    	gmo.options = MQConstants.MQPMO_ASYNC_RESPONSE;
    	MQMessage mqMessage = new MQMessage();
    	queue.get(mqMessage, gmo);
    	lmmessage = mqMessage.readStringOfByteLength(mqMessage.getMessageLength());
    	System.out.println("reading message "+lmmessage);
    	queue.close();
    	MQAsyncStatus asyncStatus = qMgr.getAsyncStatus();
    	System.out.println("reading message asyncStatus "+asyncStatus);
    	} catch (MQException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    			                 
    	return lmmessage;    	
    }    
}