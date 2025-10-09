package com.vinsguru.user.util;

import com.vinsguru.common.Ticker;
import com.vinsguru.user.Holding;
import com.vinsguru.user.StockTradeRequest;
import com.vinsguru.user.StockTradeResponse;
import com.vinsguru.user.UserInformation;
import com.vinsguru.user.enitity.PortfolioItem;
import com.vinsguru.user.enitity.User;

import java.util.List;

public class EntityMesssageMapper {
    public static UserInformation toUserInformation(User user, List<PortfolioItem> items){
       var holdings = items.stream()
               .map(i-> Holding.newBuilder().setTicker(i.getTicker()).setQuantity(i.getQuantity()).build())
               .toList();

       return UserInformation.newBuilder()
               .setUserId(user.getId())
               .setName(user.getName())
               .setBalance(user.getBalance())
               .addAllHoldings(holdings)
               .build();
    }

    public static PortfolioItem toPortfolioItem(StockTradeRequest request){
        var item = new PortfolioItem();
        item.setUserId(request.getUserId());
        item.setTicker(request.getTicker());
        item.setQuantity(request.getQuantity());
        return item;

    }

    public static StockTradeResponse toStockTradeResponse(StockTradeRequest request, int balance){
        return StockTradeResponse.newBuilder()
                .setUserId(request.getUserId())
                .setPrice(request.getPrice())
                .setBalance(balance)
                .setTicker(request.getTicker())
                .setQuantity(request.getQuantity())
                .setAction(request.getAction())
                .setTotalPrice(request.getPrice()*request.getQuantity())
                .build();
    }
}
