//package utils;
//
//import org.testng.IRetryAnalyzer;
//import org.testng.ITestResult;
//
//import static org.testng.TestNGAntTask.Mode.junit;
//
//public class Retry implements IRetryAnalyzer {
//
//    private int count = 0;
//    private static final int maxTry = 2; // retry 2 times
//
//    @Override
//    public boolean retry(ITestResult result) {
//
//        if (count < maxTry) {
//            count++;
//            System.out.println("Retrying Test: " + result.getName() + " | Attempt: " + count);
//            return true;
//        }
//
//        return false;
//    }
//}