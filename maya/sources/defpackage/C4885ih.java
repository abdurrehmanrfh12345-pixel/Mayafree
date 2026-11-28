package defpackage;

import android.content.Intent;
import android.os.Build;
import android.provider.ContactsContract;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: ih, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4885ih extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6315oP0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4885ih(C6315oP0 c6315oP0, int i) {
        super(0);
        this.O = i;
        this.P = c6315oP0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.b("android.permission.RECORD_AUDIO");
                return C0589Fq2.a;
            case 1:
                this.P.b("android.permission.RECORD_AUDIO");
                return C0589Fq2.a;
            case 2:
                this.P.b(AbstractC1815Rl1.g("maya-backup-", new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()), ".json"));
                return C0589Fq2.a;
            case 3:
                this.P.b(new String[]{"application/json", "text/plain", "application/octet-stream", "*/*"});
                return C0589Fq2.a;
            case 4:
                this.P.b(Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"} : new String[]{"android.permission.ACCESS_FINE_LOCATION"});
                return C0589Fq2.a;
            case 5:
                this.P.b("*/*");
                return C0589Fq2.a;
            case 6:
                this.P.b(new String[]{"*/*"});
                return C0589Fq2.a;
            case 7:
                this.P.b(null);
                return C0589Fq2.a;
            case 8:
                this.P.b("android.permission.READ_CONTACTS");
                return C0589Fq2.a;
            case 9:
                try {
                    this.P.b(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI));
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            case 10:
                try {
                    this.P.b(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI));
                } catch (Throwable unused2) {
                }
                return C0589Fq2.a;
            case 11:
                this.P.b("android.permission.CAMERA");
                return C0589Fq2.a;
            case 12:
                int i = Build.VERSION.SDK_INT;
                this.P.b(i >= 34 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"} : i >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                this.P.b("image/*");
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                this.P.b(new String[]{"*/*"});
                return C0589Fq2.a;
            case 15:
                this.P.b(new String[]{"android.permission.CALL_PHONE"});
                return C0589Fq2.a;
            case 16:
                this.P.b(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                this.P.b(new String[]{"android.permission.READ_CONTACTS"});
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                this.P.b(new String[]{"android.permission.SEND_SMS"});
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P.b(Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                return C0589Fq2.a;
            case 20:
                this.P.b(new String[]{"android.permission.READ_PHONE_STATE", "android.permission.ANSWER_PHONE_CALLS", "android.permission.READ_CALL_LOG"});
                return C0589Fq2.a;
            case 21:
                this.P.b(new String[]{"android.permission.BLUETOOTH_CONNECT"});
                return C0589Fq2.a;
            case 22:
                this.P.b(new String[]{"android.permission.POST_NOTIFICATIONS"});
                return C0589Fq2.a;
            case 23:
                this.P.b(new String[]{"android.permission.RECORD_AUDIO"});
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.P.b(new String[]{"android.permission.CAMERA"});
                return C0589Fq2.a;
            case 25:
                int i2 = Build.VERSION.SDK_INT;
                this.P.b(i2 >= 34 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"} : i2 >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                return C0589Fq2.a;
            case 26:
                this.P.b("android.permission.CAMERA");
                return C0589Fq2.a;
            default:
                this.P.b("android.permission.CAMERA");
                return C0589Fq2.a;
        }
    }
}
