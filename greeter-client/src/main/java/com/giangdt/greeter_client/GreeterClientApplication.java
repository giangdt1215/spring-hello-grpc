package com.giangdt.greeter_client;

import com.giangdt.greeter.HelloReply;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.ImportGrpcClients;

import com.giangdt.greeter.GreeterGrpc;
import com.giangdt.greeter.HelloRequest;
import com.giangdt.greeter.HelloReply;

@SpringBootApplication
@ImportGrpcClients(target = "greeter", types = GreeterGrpc.GreeterBlockingStub.class)
public class GreeterClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(GreeterClientApplication.class, args);
	}

	@Bean
	CommandLineRunner runner(GreeterGrpc.GreeterBlockingStub greeterStub) {
		return args -> {
			HelloRequest request = HelloRequest.newBuilder().setName("Giang Dang").build();
			HelloReply reply = greeterStub.sayHello(request);
			System.out.println(reply.getMessage());
		};
	}
}
