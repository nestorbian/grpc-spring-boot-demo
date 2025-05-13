package org.nestor;



import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.nestor.grpc.lib.HelloReply;
import org.nestor.grpc.lib.HelloRequest;
import org.nestor.grpc.lib.SimpleGrpc;

import java.util.Date;


@GrpcService
public class GrpcServerService extends SimpleGrpc.SimpleImplBase {

    @Override
    public void sayHello(HelloRequest request,
                         StreamObserver<HelloReply> responseObserver) {
        HelloReply reply = HelloReply.newBuilder().setMessage("你好， " + request.getName() + ", " + new Date()).build();
        System.err.println(reply);
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}