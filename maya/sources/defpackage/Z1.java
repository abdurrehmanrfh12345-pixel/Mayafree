package defpackage;

import android.content.Context;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class Z1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ C4971j2 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z1(C4971j2 c4971j2) {
        super(0);
        this.O = c4971j2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C4971j2 c4971j2 = this.O;
        Context context = c4971j2.a;
        Context context2 = c4971j2.a;
        try {
            try {
                return EncryptedSharedPreferences.create(context2, "maya_sync_secure", new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            } catch (Exception unused) {
                context2.deleteSharedPreferences("maya_sync_secure");
                return context2.getSharedPreferences("maya_sync_secure_fallback", 0);
            }
        } catch (Throwable unused2) {
            return context2.getSharedPreferences("maya_sync_secure_fallback", 0);
        }
    }
}
