package com.vinsguru.user.service;

import com.vinsguru.user.*;
import com.vinsguru.user.service.handler.StockTradeRequestHandler;
import com.vinsguru.user.service.handler.UserInformationRequestHandler;
import io.grpc.stub.StreamObserver;

public class UserService extends UserServiceGrpc.UserServiceImplBase {

    private final UserInformationRequestHandler userInformationRequestHandler;
    private final StockTradeRequestHandler tradeRequestHandler;

    public UserService(UserInformationRequestHandler userInformationRequestHandler, StockTradeRequestHandler tradeRequestHandler) {
        this.userInformationRequestHandler = userInformationRequestHandler;
        this.tradeRequestHandler = tradeRequestHandler;
    }

    @Override
    public void tradeStock(StockTradeRequest request, StreamObserver<StockTradeResponse> responseObserver) {
      var response =TradeAction.SELL
              .equals(request.getAction())
              ? this.tradeRequestHandler.sellStock(request)
              : this.tradeRequestHandler.buyStock(request);

      responseObserver.onNext(response);
      responseObserver.onCompleted();  
    }

    @Override
    public void getUserInformation(UserInformationRequest request, StreamObserver<UserInformation> responseObserver) {
        var userInformation = this.userInformationRequestHandler.getUserInformation(request);
        responseObserver.onNext(userInformation);
        responseObserver.onCompleted();
    }


}
