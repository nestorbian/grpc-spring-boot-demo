package org.nestor;


import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.nestor.grpc.lib.SimpleGrpc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;

@RestController
public class GrpcClientController {

    @Autowired
    private GrpcClientService grpcClientService;

    @GrpcClient("local-grpc-server")
    private SimpleGrpc.SimpleBlockingStub simpleStub;// 不同bean赋值的是不同实例对象

    @RequestMapping("/")
    public String printMessage(@RequestParam(defaultValue = "will") String name) {
        return grpcClientService.sendMessage(name);
    }

    public static void main(String[] args) {
        // ManagedChannel channel = ManagedChannelBuilder.forTarget("static://127.0.0.1:9898,127.0.0.1:9899")
        //         .keepAliveWithoutCalls(true).usePlaintext().build();
        // SimpleGrpc.SimpleBlockingStub stub = SimpleGrpc.newBlockingStub(channel);
        System.out.println(new File("").getAbsolutePath());
    }
}

