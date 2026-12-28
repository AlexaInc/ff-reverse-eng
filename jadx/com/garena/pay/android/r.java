package com.garena.pay.android;

import com.garena.pay.android.data.TransactionInfo;
import com.garena.pay.android.data.TransactionStatus;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface r {
    void onPaymentProcessed(TransactionStatus transactionStatus, Exception exc, TransactionInfo transactionInfo);
}
