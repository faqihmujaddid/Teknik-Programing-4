package sorting;

public class Salesperson implements Comparable
{
    private String firstName, lastName;
    private int totalSales;

    public Salesperson (String first, String last, int sales)
    {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    public String toString()
    {
        return lastName + ", " + firstName + ": \t" + totalSales;
    }

    public boolean equals (Object other)
    {
        return (lastName.equals(((Salesperson)other).getLastName()) &&
                firstName.equals(((Salesperson)other).getFirstName()));
    }

    public int compareTo(Object other)
    {
        Salesperson sp = (Salesperson) other;

        if(totalSales > sp.getSales())
            return 1;
        else if(totalSales < sp.getSales())
            return -1;
        else
        {
            int lastCompare = lastName.compareTo(sp.getLastName());

            if(lastCompare != 0)
                return lastCompare;
            else
                return firstName.compareTo(sp.getFirstName());
        }
    }

    public String getFirstName()
    {
        return firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public int getSales()
    {
        return totalSales;
    }
}