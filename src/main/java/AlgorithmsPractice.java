public class AlgorithmsPractice {
    public static void main(String[] args) {

        System.out.println("Hello Java");

        StringPractice.printName();
        StringPractice.printCity();
        StringPractice.stringConcatenation();

        VariablesPractice.stringVariable();
        VariablesPractice.intVariable();
        VariablesPractice.doubleVariable();
        VariablesPractice.charVariable();
        VariablesPractice.booleanVariable();
        VariablesPractice.objectVariable();

        ParametersPractice.oneParameter("John");
        ParametersPractice.twoParameters("John", 30);
        ParametersPractice.threeParameters("John", 30, 25000.95);

        LoopsPractice.printEquals();
        LoopsPractice.printNumbers();
        LoopsPractice.printNumbersUpToFive();

        IfStatementPractice.runFizzBuzz(30);

        ArraysAndListPractice.arraysPractice();
        ArraysAndListPractice.listsPractice();

    }
}
