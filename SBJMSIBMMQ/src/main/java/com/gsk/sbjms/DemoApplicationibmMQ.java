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
// import jakarta.jms.ConnectionFactory;
// import org.springframework.jms.connection.
import com.ibm.mq.*;
import com.ibm.mq.constants.MQConstants;


// @SpringBootApplication
@Configuration
@EnableJms
public class DemoApplicationibmMQ {

    /*public static void main(String[] args) {
        SpringApplication.run(DemoApplicationibmMQ.class, args);
    }*/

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
    	//mqMessage
    	// return queue;

        //cf.setHostName("GSK01");
        //cf.setPort(1414); // Replace with your actual port
        //cf.setChannel("SVRCON"); // Replace with your actual channel
        // cf.setTransportType(com.ibm.mq.jms.JMSC.MQJMS_TP_DIRECT_TCPIP); // Adjust as needed
        // cf.setTransportType(com.ibm.mq.jms.JMSC.MQJMS_TP_DIRECT_TCPIP); // Adjust as needed
        // cf.setTransportType(WMQConstants.WMQ_CM_DIRECT_HTTP); // Adjust as needed
        
        // return (ConnectionFactory) new CachingConnectionFactory((jakarta.jms.ConnectionFactory) cf);
        // return new CachingConnectionFactory(cf);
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
    	// return queue;

        //cf.setHostName("GSK01");
        //cf.setPort(1414); // Replace with your actual port
        //cf.setChannel("SVRCON"); // Replace with your actual channel
        // cf.setTransportType(com.ibm.mq.jms.JMSC.MQJMS_TP_DIRECT_TCPIP); // Adjust as needed
        // cf.setTransportType(com.ibm.mq.jms.JMSC.MQJMS_TP_DIRECT_TCPIP); // Adjust as needed
        // cf.setTransportType(WMQConstants.WMQ_CM_DIRECT_HTTP); // Adjust as needed
        
        // return (ConnectionFactory) new CachingConnectionFactory((jakarta.jms.ConnectionFactory) cf);
        // return new CachingConnectionFactory(cf);
    }

    /*@Bean
    public JmsTemplate jmsTemplate(ConnectionFactory connectionFactory) {
        // return new JmsTemplate((jakarta.jms.ConnectionFactory) connectionFactory);
    	// return new JmsTemplate((jakarta.jms.ConnectionFactory) connectionFactory);
    	// return (JmsTemplate) connectionFactory;
    	return new JmsTemplate(connectionFactory);
    }*/
}