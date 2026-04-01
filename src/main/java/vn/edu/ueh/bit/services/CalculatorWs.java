package vn.edu.ueh.bit.services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService
public interface CalculatorWs {

    @WebMethod
    int add(int num1, int num2);

    @WebMethod
    int subtract(int num1, int num2);

    @WebMethod
    double multiply(double num1, double num2);

    @WebMethod
    double divide(double num1, double num2);
}