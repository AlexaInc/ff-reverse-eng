package com.beetalk.sdk.account;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends android.accounts.AbstractAccountAuthenticator {
    public a(android.content.Context context) {
        super(context);
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public android.os.Bundle addAccount(android.accounts.AccountAuthenticatorResponse accountAuthenticatorResponse, java.lang.String str, java.lang.String str2, java.lang.String[] strArr, android.os.Bundle bundle) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public android.os.Bundle confirmCredentials(android.accounts.AccountAuthenticatorResponse accountAuthenticatorResponse, android.accounts.Account account, android.os.Bundle bundle) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public android.os.Bundle editProperties(android.accounts.AccountAuthenticatorResponse accountAuthenticatorResponse, java.lang.String str) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public android.os.Bundle getAccountRemovalAllowed(android.accounts.AccountAuthenticatorResponse accountAuthenticatorResponse, android.accounts.Account account) {
        return super.getAccountRemovalAllowed(accountAuthenticatorResponse, account);
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public android.os.Bundle getAuthToken(android.accounts.AccountAuthenticatorResponse accountAuthenticatorResponse, android.accounts.Account account, java.lang.String str, android.os.Bundle bundle) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public java.lang.String getAuthTokenLabel(java.lang.String str) {
        return str;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public android.os.Bundle hasFeatures(android.accounts.AccountAuthenticatorResponse accountAuthenticatorResponse, android.accounts.Account account, java.lang.String[] strArr) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public android.os.Bundle updateCredentials(android.accounts.AccountAuthenticatorResponse accountAuthenticatorResponse, android.accounts.Account account, java.lang.String str, android.os.Bundle bundle) {
        return null;
    }
}
