public class ClassesChallenge {
    public static void main(String[] args) throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.setAccountNumber("12345");
        bankAccount.setCustomerName("Bill Gates");
        bankAccount.setEmail("bill.gates@outlook.com");
        bankAccount.setPhoneNumber("8888888888");
        bankAccount.depositFund(10000);
        System.out.println("Account details after deposit:" + bankAccount);
        bankAccount.withDrawFund(5000);
        System.out.println("Account details after withdraw:" + bankAccount);

        BankAccount bankAccount1 = new BankAccount();
        bankAccount1.setAccountNumber("67890");
        bankAccount1.setCustomerName("Warren Buffet");
        bankAccount1.setEmail("warren.buffet@berkshire.com");
        bankAccount1.setPhoneNumber("9999999999");
        bankAccount1.depositFund(4000);
        System.out.println("After deposit:" + bankAccount1);
        bankAccount1.withDrawFund(3000);
        System.out.println("After withdraw:" + bankAccount1);
    }
}
