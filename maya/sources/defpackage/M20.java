package defpackage;

import android.content.Context;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class M20 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ Context O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M20(Context context, N20 n20) {
        super(0);
        this.O = context;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Context context = this.O;
        try {
            try {
                return EncryptedSharedPreferences.create(context, "maya_email", new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            } catch (Exception unused) {
                context.deleteSharedPreferences("maya_email");
                return context.getSharedPreferences("maya_email_fallback", 0);
            }
        } catch (Throwable unused2) {
            return context.getSharedPreferences("maya_email_fallback", 0);
        }
    }
}
