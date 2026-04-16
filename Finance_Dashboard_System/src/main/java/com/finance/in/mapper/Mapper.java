package com.finance.in.mapper;

import com.finance.in.dto.TransactionDto;
import com.finance.in.dto.UserDto;
import com.finance.in.entity.Transaction;
import com.finance.in.entity.User;

public class Mapper {

    // USER → DTO
    public static UserDto toDto(User u) {
        UserDto d = new UserDto();
        d.setId(u.getId());
        d.setName(u.getName());
        d.setEmail(u.getEmail());
        d.setRole(u.getRole());
        d.setActive(u.isActive());
        return d;
    }

    // DTO → USER
    public static User toEntity(UserDto d) {
        User u = new User();
        u.setId(d.getId());
        u.setName(d.getName());
        u.setPassword(d.getPassword());
        u.setEmail(d.getEmail());
        u.setRole(d.getRole());
        u.setActive(d.isActive());
        return u;
    }

    // TRANSACTION → DTO
    public static TransactionDto toDto(Transaction t) {
        TransactionDto d = new TransactionDto();
        d.setUserId(t.getUser().getId());
        d.setAmount(t.getAmount());
        d.setType(t.getType());
        d.setCategory(t.getCategory());
        d.setNotes(t.getNotes());
        d.setDate(t.getDate()); // ✅ added

        if (t.getUser() != null) {
            d.setId(t.getUser().getId()); // ✅ fixed
        }

        return d;
    }

    // DTO → TRANSACTION
    public static Transaction toEntity(TransactionDto d, User user) {
        Transaction t = new Transaction();
        t.setId(d.getId());
        t.setAmount(d.getAmount());
        t.setType(d.getType());
        t.setCategory(d.getCategory());
        t.setNotes(d.getNotes());
        t.setDate(d.getDate());
        t.setUser(user); // ✅ important
        return t;
    }
}