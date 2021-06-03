package com.example.User.Service;

import com.example.User.Model.*;

import java.util.List;

public interface UserService {

   Account SaveAccount(Account account);



  // CardVirtual SaveVCard(CardVirtual card);

   Transaction saveTransaction(Transaction transaction);

   public User getUserById(String id);

   public Branch getBranchByName(String bank);

   public boolean getUserByphoneNumber(String phoneNumber);

   public List<User> getAccountByPendingUser(Boolean acountVerified);

   public User getUserAsObjectByphoneNumber(String phoneNumber);


   public Account getAccountById(String id);

   public  Account getAccountByUser (String user);

   Branch saveBranch(Branch branch);

   Bank saveBank(Bank bank);

   public Account getAccountByUserField(String user);













}
