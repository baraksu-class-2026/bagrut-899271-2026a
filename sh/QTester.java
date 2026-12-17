import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class QTester {

  public static void main(String[] args) {
    
    org.junit.runner.Result result = org.junit.runner.JUnitCore.runClasses(Q02b1Tester.class);
    for (org.junit.runner.notification.Failure f : result.getFailures()) {
      System.out.println(f);
    }
    int passedTests = (result.getRunCount() - result.getFailureCount());
    int totalTests = result.getRunCount();
    System.out.println("Comment :=>> Passed: " + passedTests + "/" + totalTests);
    int calculatedGrade = (int) Math.round(((double) passedTests / totalTests) * 100);
            
    System.out.println("Comment :=>> Total Score:" + calculatedGrade + "%");
    System.out.println("Grade :=>> "+calculatedGrade);
    
  }

}
