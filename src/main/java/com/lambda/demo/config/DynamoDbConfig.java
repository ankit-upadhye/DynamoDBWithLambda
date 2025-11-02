package com.lambda.demo.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

@Configuration
public class DynamoDbConfig {

	@Bean("dynamoDbEnhancedClient")
	DynamoDbEnhancedClient dynamoDbEnhancedClient()
	{
		DynamoDbClient dynamoDbClient=DynamoDbClient.builder().region(Region.AP_SOUTH_1).credentialsProvider(DefaultCredentialsProvider.create()).build();
		return DynamoDbEnhancedClient.builder().dynamoDbClient(dynamoDbClient).build();
	}
}
