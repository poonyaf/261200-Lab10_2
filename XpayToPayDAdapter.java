public class XpayToPayDAdapter implements PayD{
    private final Xpay xpay;
    public XpayToPayDAdapter(Xpay xpay) { //Indicating the xpay
        this.xpay = xpay;
    }

    @Override
    public Long getCreditCardNo() { //call PayD method
        return Long.valueOf(xpay.getCreditCardNo()); //XPay method, changing to long matching PayD interface
    }

    @Override
    public String getCardOwnerName() { //call PayD method
        return xpay.getCustomerName(); //XPay method
    }

    @Override
    public String getCardExpMonthYear() { //call PayD method
        return xpay.getCardExpMonth() + "/"
                + xpay.getCardExpYear(); //XPay method
    }

    @Override
    public Integer getCVVNo() { //call PayD method
        return Integer.valueOf(xpay.getCardCVVNo()); //XPay method, changing to Integer matching PayD interface
    }

    @Override
    public Double getTotalAmount() { //call PayD method
        return xpay.getAmount(); //XPay method
    }

    @Override
    public void setCreditCardNo(long creditCardNo) { //call PayD method
        xpay.setCreditCardNo(String.valueOf(creditCardNo)); //XPay method, changing to String before setting the value
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) { //call PayD method
        xpay.setCustomerName(cardOwnerName); //XPay method
    }

    @Override
    public void setCardExpMonthYear(String cardExpMonthYear) { //call PayD method
        xpay.setCardExpMonth(cardExpMonthYear.substring(0,2)); //XPay method
        xpay.setCardExpYear(cardExpMonthYear.substring(3,5)); //XPay method
    }

    @Override
    public void setCVVNo(Integer cVVNo) { //call PayD method
        xpay.setCardCVVNo(cVVNo.shortValue()); //XPay method, changing to short before setting the value
    }

    @Override
    public void setTotalAmount(Double totalAmount) { //call PayD method
        xpay.setAmount(totalAmount); //XPay method
    }
}
