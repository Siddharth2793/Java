/**
 * This is the challenge mentioned in video no.80
 */
public class BankAccount {
  private String accountNumber;
  private String customerName;
  private int accountBalance;
  private String email;
  private String phoneNumber;

  public String getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public String getCustomerName() {
    return customerName;
  }

  public void setCustomerName(String customerName) {
    this.customerName = customerName;
  }

  public int getAccountBalance() {
    return accountBalance;
  }

  private void setAccountBalance(int accountBalance) {
    this.accountBalance = accountBalance;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public void depositFund(int amount) {
    System.out.println("Adding funds: " + amount + " in account: " + accountNumber);
    setAccountBalance(accountBalance += amount);

  }

  public void withDrawFund(int amount) {
    System.out.println("Withdrawing funds: " + amount + " in account: " + accountNumber);
    if ((getAccountBalance() - amount < 3000)) {
      System.out.println("Cannot withdraw");
    } else {
      setAccountBalance(accountBalance -= amount);
    }
  }

  public String toString() {
    StringBuilder builder = new StringBuilder();
    builder.append("Account details:\n")
        .append("Customer Name:" + getCustomerName())
        .append("\nAccount Number: " + getAccountNumber())
        .append("\nAccount Balance: " + getAccountBalance());
    return builder.toString();
  }
}
