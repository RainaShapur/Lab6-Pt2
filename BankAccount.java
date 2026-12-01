/**
 * BankAccount stores a savings account's balance and interest rate and 
 * tracks total deposits, withdrawals, and interest.
 *
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-11-29
 */
public class BankAccount
{
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;

    /**
     * No-arg constructor that sets the monthly interest rate to 4.4% / 12.
     */
    public BankAccount()
    {
        monthlyIntRate = 0.044 / 12;
    }

    /**
     * Constructor for a whole dollar starting balance.
     *
     * @param inBalance the starting balance
     * @param intRate the annual interest rate
     */
    public BankAccount(int inBalance, double intRate)
    {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Constructor for a currency starting balance.
     *
     * @param inBalance the starting balance
     * @param intRate the annual interest rate
     */
    public BankAccount(double inBalance, double intRate)
    {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Adds a deposit to the balance and the deposit total.
     *
     * @param add the deposit amount
     */
    public void makeDeposit(double add)
    {
        balance += add;
        deposit += add;
    }

    /**
     * Adds a whole dollar deposit to the balance and the deposit total.
     *
     * @param add the deposit amount
     */
    public void makeDeposit(int add)
    {
        balance += add;
        deposit += add;
    }

    /**
     * Subtracts a withdrawal from the balance and adds it to the withdrawal total.
     *
     * @param sub the withdrawal amount
     */
    public void makeWithdraw(double sub)
    {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Subtracts a whole dollar withdrawal from the balance and adds it to the withdrawal total.
     *
     * @param sub the withdrawal amount
     */
    public void makeWithdraw(int sub)
    {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Calculates monthly interest and adds it to the balance if  balance is above 0.
     */
    public void calcInterest()
    {
        if (balance > 0)
        {
            double monthInterest = balance * monthlyIntRate;
            balance += monthInterest;
            interest += monthInterest;
        }
    }

    /**
     * Returns the current balance.
     *
     * @return the balance
     */
    public double getBalance()
    {
        return balance;
    }

    /**
     * Returns the total amount deposited.
     *
     * @return the total deposits
     */
    public double getDeposit()
    {
        return deposit;
    }

    /**
     * Returns the total amount withdrawn.
     *
     * @return the total withdrawals
     */
    public double getWithdraw()
    {
        return withdraw;
    }

    /**
     * Returns the total interest earned.
     *
     * @return the total interest
     */
    public double getInterest()
    {
        return interest;
    }
}