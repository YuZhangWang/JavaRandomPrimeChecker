/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:41
 * @link: https://yuzhang.wang/
 */

import java.util.Random;

public class Prime
{
    public static boolean IsPrime(int CandidateValue)
    {
        if (CandidateValue < 2)
        {
            return false;
        }
        for (int Divisor = 2; Divisor * Divisor <= CandidateValue; Divisor++)
        {
            if (CandidateValue % Divisor == 0)
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args)
    {
        Random RandomGenerator = new Random();
        for (int Index = 0; Index < 999; Index++)
        {
            int CandidateValue = RandomGenerator.nextInt(1000);
            if (IsPrime(CandidateValue))
            {
                System.out.print(CandidateValue + "是素数"
                                 + " ");
            }
            else
            {
                System.out.print(CandidateValue + "不是素数"
                                 + " ");
            }
        }
    }
}
