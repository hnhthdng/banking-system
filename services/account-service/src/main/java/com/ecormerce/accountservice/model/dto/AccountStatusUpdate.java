package com.ecormerce.accountservice.model.dto;
import com.ecormerce.accountservice.model.AccountStatus;
import lombok.Data;

@Data
public class AccountStatusUpdate {
    AccountStatus accountStatus;
}