package com.invoicegenerator.context;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.invoicegenerator.services.InvoiceService;
import com.invoicegenerator.services.UserService;

public class Application {

    public static final UserService userService = new UserService();
    public static final InvoiceService invoiceService = new InvoiceService(userService);
    public static final ObjectMapper objectMapper = new ObjectMapper();
}
