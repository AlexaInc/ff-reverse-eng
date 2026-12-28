package com.garena.sdkunity;

import com.garena.pay.android.data.TransactionInfo;
import com.garena.pay.android.data.TransactionStatus;
import com.garena.pay.android.l;
import com.garena.pay.android.r;
import k1.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class EventPayResponseCallbackImpl implements r {
    EventPayResponseCallbackImpl() {
    }

    public void onEventPayInitFailure(int i5, Exception exc) {
        ProcessPaymentResult processPaymentResult = new ProcessPaymentResult();
        if (i5 != 0) {
            switch (i5) {
                case 4001:
                    processPaymentResult.errorCode = 4500;
                    processPaymentResult.errorMessage = "invalid_event";
                    break;
                case 4002:
                    processPaymentResult.errorCode = 4501;
                    processPaymentResult.errorMessage = "txn_pending";
                    break;
                case 4003:
                    processPaymentResult.errorCode = 4502;
                    processPaymentResult.errorMessage = "unknown";
                    break;
                default:
                    processPaymentResult.errorCode = l.PAYMENT_GENERAL_ERROR.b().intValue();
                    break;
            }
        } else {
            processPaymentResult.errorCode = l.PAYMENT_INVALID_SERVER_RESPONSE.b().intValue();
            processPaymentResult.errorMessage = "false_init";
        }
        TransactionStatus transactionStatus = TransactionStatus.CLOSED_WITH_ERROR;
        processPaymentResult.status = transactionStatus.b().intValue();
        processPaymentResult.transactionStatus = transactionStatus.b().intValue();
        processPaymentResult.resultCode = e.a.ERROR.b().intValue();
        UnityMessage.getInstance().sendToUnity("onEventPaymentProcessed_Exception", processPaymentResult);
    }

    @Override // com.garena.pay.android.r
    public void onPaymentProcessed(TransactionStatus transactionStatus, Exception exc, TransactionInfo transactionInfo) {
        UnityMessage.getInstance().sendToUnity(transactionStatus.b().intValue() >= TransactionStatus.CLOSED_WITH_ERROR.b().intValue() ? "onEventPaymentProcessed_Exception" : "onEventPaymentProcessed", IAP.Convert(transactionInfo, transactionStatus, exc));
    }
}
