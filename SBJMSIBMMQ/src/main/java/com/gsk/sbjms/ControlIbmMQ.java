package com.gsk.sbjms;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.ibm.mq.*;
import com.ibm.mq.constants.MQConstants;

@SpringBootApplication
@Service
@Configuration
public class ControlIbmMQ {
	@Autowired
	public DemoApplicationibmMQ lDemoApplicationibmMQ;
	
	
	String lputmsg = lDemoApplicationibmMQ.putMsgOnQueue("<hello>world</hello>");
	// System.out.println("reading message asyncStatus "+lputmsg);
	String lgetmsg = lDemoApplicationibmMQ.getMsgOnQueue();
	

}
