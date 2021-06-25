package com.example.User.DAO.BeneficiariesDAO;


import java.util.ArrayList;

public class BeneficiariesDAO {
    private ArrayList<BeneficiariesDetails> beneficiariesDetials;

    public BeneficiariesDAO() {
    }

    public BeneficiariesDAO(ArrayList<BeneficiariesDetails> beneficiariesDetials) {
        this.beneficiariesDetials = beneficiariesDetials;
    }

    public ArrayList<BeneficiariesDetails> getBeneficiariesDetials() {
        return beneficiariesDetials;
    }

    public void setBeneficiariesDetials(ArrayList<BeneficiariesDetails> beneficiariesDetials) {
        this.beneficiariesDetials = beneficiariesDetials;
    }
}
