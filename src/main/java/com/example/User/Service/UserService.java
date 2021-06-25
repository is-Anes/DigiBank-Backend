package com.example.User.Service;

import com.example.User.DAO.BeneficiariesDAO.BeneficiariesDAO;
import com.example.User.DAO.BeneficiariesDAO.BeneficiariesDetails;
import com.example.User.DAO.TransactionDAO.TransactionDAO;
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

   public  Transaction getTransactionByAccount(int senderAccountNumber);

   Branch saveBranch(Branch branch);

   Bank saveBank(Bank bank);

   public Account getAccountByUserField(String user);

   public Account getAccountByAccountNumber(String accountNumber);

   public List<TransactionDAO> queryTransactions(String accountNumber);

   public List<TransactionDAO> listTransactionsAdmin();

   public List<BeneficiariesDAO> listBeneficiaries(String id);









}
