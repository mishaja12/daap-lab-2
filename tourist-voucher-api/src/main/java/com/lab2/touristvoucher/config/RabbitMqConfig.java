package com.lab2.touristvoucher.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    public static final String EXCHANGE_NAME = "tourist-voucher-exchange";
    public static final String QUEUE_NAME = "tourist-vouchers";
    public static final String ROUTING_KEY = "voucher.created";

    @Bean
    public DirectExchange touristVoucherExchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue touristVouchersQueue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public Binding voucherBinding(Queue touristVouchersQueue, DirectExchange touristVoucherExchange) {
        return BindingBuilder.bind(touristVouchersQueue).to(touristVoucherExchange).with(ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter jsonMessageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter);
        return template;
    }
}
