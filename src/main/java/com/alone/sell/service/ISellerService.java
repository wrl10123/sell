package com.alone.sell.service;

import com.alone.sell.dataobject.SellerInfo;

/**
 * @author Wang Renlei
 * @Date 2020/3/27 0027
 */
public interface ISellerService {

    SellerInfo findSellerInfoByOpenid(String openid);

}
