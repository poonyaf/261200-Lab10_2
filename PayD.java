public interface PayD {
    Long getCreditCardNo();
    String getCardOwnerName();
    String getCardExpMonthYear(); //Different name
    Integer getCVVNo(); //Different type (Xpay : Short)
    Double getTotalAmount(); //Different name

    void setCreditCardNo(long creditCardNo);
    void setCardOwnerName(String cardOwnerName);
    void setCardExpMonthYear(String cardExpMonthYear);
    void setCVVNo(Integer cVVNo);
    void setTotalAmount(Double totalAmount);
}