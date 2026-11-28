package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class I3 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I3(int i, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(1);
        this.O = i;
        this.P = context;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        boolean z = true;
        switch (this.O) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    Context context = this.P;
                    AbstractC3098bY2.a = false;
                    AbstractC3098bY2.b = false;
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_safe_start", 0).edit().putLong("until", 0L).putLong("ignore_before", System.currentTimeMillis()).apply();
                    } catch (Throwable unused) {
                    }
                    W5.c("SAFE start cleared by the user — normal mode from now");
                    this.Q.setValue(Boolean.FALSE);
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    C3160bo0.k(this.P, false);
                }
                return C0589Fq2.a;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    C8363wb1 c8363wb1 = C8363wb1.a;
                    Context context2 = this.P;
                    C8363wb1.b = 0;
                    C8363wb1.c = false;
                    try {
                        context2.getApplicationContext().getSharedPreferences("maya_model_runtime", 0).edit().putInt("stage", 0).putLong("handled", System.currentTimeMillis()).putInt("generation", 2).apply();
                    } catch (Throwable unused2) {
                    }
                    W5.c("MODELS guard cleared by the user — every model back on from now");
                    this.Q.setValue(Boolean.FALSE);
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    C3160bo0.k(this.P, false);
                }
                return C0589Fq2.a;
            case 2:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Context context3 = this.P;
                AbstractC4088fV2.g(context3, "keep_character", booleanValue);
                this.Q.setValue(AbstractC4088fV2.c(context3));
                return C0589Fq2.a;
            case 3:
                Boolean bool = (Boolean) obj;
                boolean booleanValue2 = bool.booleanValue();
                this.Q.setValue(bool);
                try {
                    this.P.getApplicationContext().getSharedPreferences("maya_lock", 0).edit().putBoolean("auto_unlock", booleanValue2).apply();
                } catch (Throwable unused3) {
                }
                return C0589Fq2.a;
            case 4:
                EnumC0585Fp2 enumC0585Fp2 = (EnumC0585Fp2) obj;
                C0481Ep2 c0481Ep2 = AbstractC0169Bp2.a;
                Context context4 = this.P;
                AbstractC0169Bp2.b = enumC0585Fp2;
                try {
                    context4.getApplicationContext().getSharedPreferences("maya_turn_remote", 0).edit().putString("local", enumC0585Fp2.N).apply();
                } catch (Throwable unused4) {
                }
                try {
                    File file = W5.a;
                    C0481Ep2 b = AbstractC0169Bp2.b();
                    if (AbstractC0169Bp2.b == EnumC0585Fp2.SERVER) {
                        str = "server";
                    } else {
                        str = "local_" + AbstractC0169Bp2.b.N;
                    }
                    W5.c("TURN local " + AbstractC4570hQ2.a(b, str));
                } catch (Throwable unused5) {
                }
                this.Q.setValue(enumC0585Fp2);
                return C0589Fq2.a;
            case 5:
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                Context context5 = this.P;
                AbstractC4088fV2.g(context5, "enabled", booleanValue3);
                this.Q.setValue(AbstractC4088fV2.c(context5));
                return C0589Fq2.a;
            case 6:
                boolean booleanValue4 = ((Boolean) obj).booleanValue();
                Context context6 = this.P;
                AbstractC4088fV2.g(context6, "keep_wake_word", booleanValue4);
                this.Q.setValue(AbstractC4088fV2.c(context6));
                return C0589Fq2.a;
            case 7:
                boolean booleanValue5 = ((Boolean) obj).booleanValue();
                Context context7 = this.P;
                try {
                    context7.getApplicationContext().getSharedPreferences("maya_battery_saver", 0).edit().putBoolean("keep_screen_awareness", booleanValue5).apply();
                } catch (Throwable unused6) {
                }
                this.Q.setValue(AbstractC4088fV2.c(context7));
                return C0589Fq2.a;
            case 8:
                boolean booleanValue6 = ((Boolean) obj).booleanValue();
                Context context8 = this.P;
                try {
                    context8.getApplicationContext().getSharedPreferences("maya_battery_saver", 0).edit().putBoolean("keep_guardian_monitor", booleanValue6).apply();
                } catch (Throwable unused7) {
                }
                this.Q.setValue(AbstractC4088fV2.c(context8));
                return C0589Fq2.a;
            case 9:
                boolean booleanValue7 = ((Boolean) obj).booleanValue();
                Context context9 = this.P;
                AbstractC4088fV2.g(context9, "keep_character", booleanValue7);
                this.Q.setValue(AbstractC4088fV2.c(context9));
                return C0589Fq2.a;
            case 10:
                Uri uri = (Uri) obj;
                Context context10 = this.P;
                if (uri != null) {
                    try {
                        context10.getContentResolver().takePersistableUriPermission(uri, 3);
                    } catch (Throwable unused8) {
                    }
                    context10.getSharedPreferences("maya_code_export", 0).edit().putString("export_tree_uri", uri.toString()).apply();
                    this.Q.setValue(UZ2.b(context10));
                    Toast.makeText(context10, AbstractC8320wQ2.h(context10, R.string.toolsui_code_export_set, new Object[0]), 0).show();
                }
                return C0589Fq2.a;
            case 11:
                int i = Build.VERSION.SDK_INT;
                Context context11 = this.P;
                if (i < 34 ? i < 33 ? RQ2.b(context11, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(context11, "android.permission.READ_MEDIA_IMAGES") != 0 : RQ2.b(context11, "android.permission.READ_MEDIA_IMAGES") != 0 && RQ2.b(context11, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                this.Q.setValue(Boolean.valueOf(z));
                return C0589Fq2.a;
            case 12:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue8 = bool2.booleanValue();
                Map map = WR0.a;
                this.Q.setValue(bool2);
                this.P.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("use_for_personal_social", booleanValue8).apply();
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue9 = bool3.booleanValue();
                Map map2 = WR0.a;
                this.Q.setValue(bool3);
                Context context12 = this.P;
                context12.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("trends_daily", booleanValue9).apply();
                AbstractC9072zR0.a(context12);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                Boolean bool4 = (Boolean) obj;
                boolean booleanValue10 = bool4.booleanValue();
                List list = AbstractC2111Uh1.a;
                this.Q.setValue(bool4);
                Context context13 = this.P;
                context13.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("weekly_summary", booleanValue10).apply();
                AbstractC9072zR0.a(context13);
                return C0589Fq2.a;
            case 15:
                int intValue = ((Number) obj).intValue();
                C6327oS0 c6327oS0 = AbstractC6577pS0.a;
                List list2 = AbstractC2111Uh1.a;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                interfaceC1367Nd1.setValue(AbstractC6577pS0.c(this.P, C6327oS0.a((C6327oS0) interfaceC1367Nd1.getValue(), (intValue * 5) + ((C6327oS0) interfaceC1367Nd1.getValue()).a, 0, 0, 6)));
                return C0589Fq2.a;
            case 16:
                int intValue2 = ((Number) obj).intValue();
                C6327oS0 c6327oS02 = AbstractC6577pS0.a;
                List list3 = AbstractC2111Uh1.a;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                interfaceC1367Nd12.setValue(AbstractC6577pS0.c(this.P, C6327oS0.a((C6327oS0) interfaceC1367Nd12.getValue(), 0, (intValue2 * 5) + ((C6327oS0) interfaceC1367Nd12.getValue()).b, 0, 5)));
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                int intValue3 = ((Number) obj).intValue();
                C6327oS0 c6327oS03 = AbstractC6577pS0.a;
                List list4 = AbstractC2111Uh1.a;
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.Q;
                interfaceC1367Nd13.setValue(AbstractC6577pS0.c(this.P, C6327oS0.a((C6327oS0) interfaceC1367Nd13.getValue(), 0, 0, (intValue3 * 5) + ((C6327oS0) interfaceC1367Nd13.getValue()).c, 3)));
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                int i2 = Build.VERSION.SDK_INT;
                Context context14 = this.P;
                if (i2 < 34 ? i2 < 33 ? RQ2.b(context14, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(context14, "android.permission.READ_MEDIA_IMAGES") != 0 : RQ2.b(context14, "android.permission.READ_MEDIA_IMAGES") != 0 && RQ2.b(context14, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                this.Q.setValue(Boolean.valueOf(z));
                return C0589Fq2.a;
            default:
                Boolean bool5 = (Boolean) obj;
                boolean booleanValue11 = bool5.booleanValue();
                this.Q.setValue(bool5);
                SharedPreferences r = C0900Iq1.a.r(this.P);
                if (r != null && (edit = r.edit()) != null && (putBoolean = edit.putBoolean("auto_grid", booleanValue11)) != null) {
                    putBoolean.apply();
                }
                return C0589Fq2.a;
        }
    }
}
