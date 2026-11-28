package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* renamed from: n50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogFragmentC5985n50 extends DialogFragment {
    public Dialog N;
    public DialogInterface.OnCancelListener O;
    public AlertDialog P;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.O;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.N;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.P == null) {
            Activity activity = getActivity();
            AbstractC8082vT2.k(activity);
            this.P = new AlertDialog.Builder(activity).create();
        }
        return this.P;
    }
}
