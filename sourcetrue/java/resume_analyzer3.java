public void sentVerifyOtp(String username,String email,String otp)  {

        String toEmail=email.charAt(0)+"*********"+email.substring(email.indexOf("@"));
        Context context = new Context();
        context.setVariable("username",username);
        context.setVariable("email",toEmail);
        context.setVariable("otp",otp);

        String mgs = templateEngine.process("verify-otp",context);

        ApiClient apiClient = Configuration.getDefaultApiClient();
        apiClient.setApiKey(apiKey);

        TransactionalEmailsApi transactionalEmailsApi = new TransactionalEmailsApi(apiClient);

        SendSmtpEmail sendSmtpEmail = new SendSmtpEmail();
        sendSmtpEmail.setSender(new SendSmtpEmailSender().name("Resume Analyser").email("a1b2c3d4w7x8y9z0@gmail.com"));
        sendSmtpEmail.setTo(Collections.singletonList(new SendSmtpEmailTo().name(username).email(email)));
        sendSmtpEmail.setSubject("Email verification OTP");
        sendSmtpEmail.setHtmlContent(mgs);

        try{
                transactionalEmailsApi.sendTransacEmail(sendSmtpEmail);
        } catch (ApiException e) {
                throw new RuntimeException(e);
        }



}