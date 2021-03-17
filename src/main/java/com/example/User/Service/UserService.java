package com.example.User.Service;

import com.example.User.Model.*;
import com.example.User.Model.Card.Card;
import com.example.User.Model.Card.PhysicalCard;

public interface UserService {

   Account SaveAccount(Account account);

   Card SaveCard(PhysicalCard card);

  // CardVirtual SaveVCard(CardVirtual card);

   Transaction saveTransaction(Transaction transaction);

   public User getUserById(String id);

   public Account getAccountById(String id);

   Branch saveBranch(Branch branch);

   Bank saveBank(Bank bank);













}
