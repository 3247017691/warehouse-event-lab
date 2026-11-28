package com.learninglab.publisher;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
@Slf4j
public class SpringAmqpTest {

     @Resource
     private RabbitTemplate rabbitTemplate;

 
     @Test
     public void testSendMessage(){
 
         String queueName = "simple.queue";
         String message = "hello,spring amqp!";
         rabbitTemplate.convertAndSend(queueName,message);
     }

}
