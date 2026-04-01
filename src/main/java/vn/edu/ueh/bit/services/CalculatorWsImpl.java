package vn.edu.ueh.bit.services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService(endpointInterface = "vn.edu.ueh.bit.services.CalculatorWs")
public class CalculatorWsImpl implements CalculatorWs {

    @WebMethod
    public int add(int num1, int num2) {
        return num1 + num2;
    }

    @WebMethod
    public int subtract(int num1, int num2) {
        return num1 - num2;
    }

    @WebMethod
    public double multiply(double num1, double num2) {
        return num1 * num2;
    }

    @WebMethod
    public double divide(double num1, double num2) {
        if (num2 == 0) throw new ArithmeticException("Cannot divide by zero");
        return num1 / num2;
    }
}