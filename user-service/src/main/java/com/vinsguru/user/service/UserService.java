package com.vinsguru.user.service;

import com.vinsguru.user.*;
import com.vinsguru.user.service.handler.StockTradeRequestHandler;
import com.vinsguru.user.service.handler.UserInformationRequestHandler;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class UserService extends UserServiceGrpc.UserServiceImplBase {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserInformationRequestHandler userInformationRequestHandler;
    private final StockTradeRequestHandler tradeRequestHandler;

    public UserService(UserInformationRequestHandler userInformationRequestHandler, StockTradeRequestHandler tradeRequestHandler) {
        this.userInformationRequestHandler = userInformationRequestHandler;
        this.tradeRequestHandler = tradeRequestHandler;
    }

    @Override
    public void tradeStock(StockTradeRequest request, StreamObserver<StockTradeResponse> responseObserver) {
      logger.info("tradeStock called - UserId: {}, Ticker: {}, Action: {}, Quantity: {}, Price: {}", 
              request.getUserId(), request.getTicker(), request.getAction(), 
              request.getQuantity(), request.getPrice());

      var response =TradeAction.SELL
              .equals(request.getAction())
              ? this.tradeRequestHandler.sellStock(request)
              : this.tradeRequestHandler.buyStock(request);

      logger.info("tradeStock response - UserId: {}, Ticker: {}, TotalPrice: {}, Balance: {}", 
              request.getUserId(), request.getTicker(), response.getTotalPrice(), response.getBalance());

      responseObserver.onNext(response);
      responseObserver.onCompleted();
      logger.info("tradeStock completed for UserId: {}", request.getUserId());
    }

    @Override
    public void getUserInformation(UserInformationRequest request, StreamObserver<UserInformation> responseObserver) {
        logger.info("getUserInformation called for UserId: {}", request.getUserId());

        var userInformation = this.userInformationRequestHandler.getUserInformation(request);

        logger.info("getUserInformation response - UserId: {}, Name: {}, Balance: {}, Holdings count: {}", 
                request.getUserId(), userInformation.getName(), 
                userInformation.getBalance(), userInformation.getHoldingsCount());

        responseObserver.onNext(userInformation);
        responseObserver.onCompleted();
        logger.info("getUserInformation completed for UserId: {}", request.getUserId());
    }


}
