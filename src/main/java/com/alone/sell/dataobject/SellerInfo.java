package com.alone.sell.dataobject;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;

/**
 * @author Wang Renlei
 * @Date 2020/3/27 0027
 */
@Data
@Entity
public class SellerInfo {

    @Id
    private String sellerId;

    private String username;
    private String password;
    private String openid;

}
