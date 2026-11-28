package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.provider.CalendarContract;
import android.provider.CallLog;
import android.telecom.TelecomManager;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.scheduled.TaskAlarmReceiver;
import com.getmaya.android.ui.UnlockActivity;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class P42 implements InterfaceC6659pm2 {
    public static final J42 d = new Object();
    public final /* synthetic */ int a;
    public final Context b;
    public final List c;

    public P42(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = context;
                this.c = TK.m("set_alarm", "set_timer", "cancel_alarm", "cancel_timer");
                return;
            case 2:
                this.b = context;
                this.c = Collections.singletonList("install_apk");
                return;
            case 3:
                this.b = context;
                this.c = TK.m("export_backup", "backup_status");
                return;
            case 4:
                this.b = context;
                this.c = TK.m("answer_call", "reject_call", "end_call", "call_speaker", "call_history", "block_number");
                return;
            case 5:
                this.b = context;
                this.c = TK.m("save_contact", "edit_contact");
                return;
            case 6:
                this.b = context;
                this.c = TK.m("set_driving_mode", "get_driving_mode");
                return;
            case 7:
                this.b = context;
                this.c = TK.m("unlock_phone", "get_lock_state");
                return;
            case 8:
                this.b = context;
                this.c = Collections.singletonList("get_now_playing");
                return;
            case 9:
                this.b = context;
                this.c = TK.m("spotify_play", "recent_songs");
                return;
            case 10:
                this.b = context;
                this.c = TK.m("get_current_time", "show_alarms", "add_calendar_event");
                return;
            default:
                this.b = context;
                this.c = TK.m("snakes_start", "snakes_roll", "snakes_status", "snakes_quit");
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0050, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ad, code lost:
    
        defpackage.PZ2.s(r1, null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList d(P42 p42, int i, EnumC5942mv enumC5942mv) {
        String str;
        String rk1;
        p42.getClass();
        ArrayList arrayList = new ArrayList(i);
        Context context = p42.b;
        Cursor query = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "name", "type", "date", "duration"}, null, null, "date DESC");
        if (query != null) {
            while (true) {
                try {
                    str = null;
                } finally {
                }
                if (arrayList.size() >= i || !query.moveToNext()) {
                    break;
                }
                int i2 = query.getInt(2);
                int ordinal = enumC5942mv.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                break;
                            }
                            if (i2 == 2) {
                            }
                        } else if (i2 != 1 && i2 != 7) {
                        }
                    } else if (i2 == 3) {
                    }
                }
                String string = query.getString(0);
                String string2 = query.getString(1);
                if (string2 != null) {
                    if (!(!AbstractC2396Xa2.p(string2))) {
                        string2 = null;
                    }
                    if (string2 != null) {
                        str = string2;
                        arrayList.add(new C1018Ju(str, string, i2, query.getLong(3), query.getLong(4)));
                    }
                }
                if (string != null) {
                    String str2 = AbstractC2396Xa2.p(string) ^ true ? string : null;
                    if (str2 != null) {
                        try {
                            rk1 = L03.r(context, str2);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (!(rk1 instanceof RK1)) {
                            str = rk1;
                        }
                        str = str;
                    }
                }
                arrayList.add(new C1018Ju(str, string, i2, query.getLong(3), query.getLong(4)));
            }
        }
        return arrayList;
    }

    public static String g(boolean z) {
        return z ? "Board Boss ke saamne screen pe hai (isi app me)." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri app mat kholna.";
    }

    private final Object k(String str, JSONObject jSONObject, CS cs) {
        Object obj;
        String string;
        JSONObject jSONObject2;
        String string2;
        if (!TX2.b(str, "get_now_playing")) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
        Context context = this.b;
        if (!C1310Mp0.z(context)) {
            JSONObject s = AbstractC8195vw.s("success", "message", "Gaana padhne ke liye notification access ON karni padegi (Permissions screen) — uske bina active media session nahi mil sakti.", false);
            if (AbstractC2396Xa2.p("needs_permission")) {
                return s;
            }
            s.put("_reason", "needs_permission");
            return s;
        }
        try {
            List<MediaController> activeSessions = ((MediaSessionManager) context.getSystemService("media_session")).getActiveSessions(new ComponentName(context, (Class<?>) MayaNotificationListener.class));
            Iterator<T> it = activeSessions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                PlaybackState playbackState = ((MediaController) obj).getPlaybackState();
                if (playbackState != null && playbackState.getState() == 3) {
                    break;
                }
            }
            MediaController mediaController = (MediaController) obj;
            if (mediaController == null && (mediaController = (MediaController) SK.M(activeSessions)) == null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("success", false);
                jSONObject3.put("message", "Abhi koi gaana/media chalta hua nahi mila.");
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    jSONObject3.put("_reason", "nothing_to_do");
                }
                return jSONObject3;
            }
            MediaMetadata metadata = mediaController.getMetadata();
            String obj2 = (metadata == null || (string2 = metadata.getString("android.media.metadata.TITLE")) == null) ? null : AbstractC1564Pa2.s0(string2).toString();
            String str2 = "";
            if (obj2 == null) {
                obj2 = "";
            }
            if (metadata == null || (string = metadata.getString("android.media.metadata.ARTIST")) == null) {
                string = metadata != null ? metadata.getString("android.media.metadata.ALBUM_ARTIST") : null;
            }
            String obj3 = string != null ? AbstractC1564Pa2.s0(string).toString() : null;
            if (obj3 == null) {
                obj3 = "";
            }
            String packageName = mediaController.getPackageName();
            if (packageName == null) {
                packageName = "media app";
            } else {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    packageName = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
                } catch (Exception unused) {
                }
            }
            PlaybackState playbackState2 = mediaController.getPlaybackState();
            boolean z = playbackState2 != null && playbackState2.getState() == 3;
            if (AbstractC2396Xa2.p(obj2)) {
                String str3 = packageName + " me kuch chal raha hai par track ka naam nahi mila.";
                jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("message", str3);
            } else {
                C3455cz1.f.g(context).a(obj2, obj3, "now_playing");
                if (!AbstractC2396Xa2.p(obj3)) {
                    str2 = " — " + obj3;
                }
                String str4 = "Abhi " + obj2 + str2 + " " + (z ? "chal raha hai" : "paused hai") + " (" + packageName + ").";
                jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("message", str4);
            }
            return jSONObject2;
        } catch (SecurityException unused2) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", "Media session padhne ki permission nahi mili — notification access dobara check karo.", false);
            if (AbstractC2396Xa2.p("needs_permission")) {
                return s2;
            }
            s2.put("_reason", "needs_permission");
            return s2;
        } catch (Exception e) {
            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Gaana padh nahi paya (", e.getMessage(), ")."), false);
            if (AbstractC2396Xa2.p("error")) {
                return s3;
            }
            s3.put("_reason", "error");
            return s3;
        }
    }

    public static long n(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, i);
        calendar.set(12, i2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= timeInMillis) {
            calendar.add(6, 1);
        }
        return calendar.getTimeInMillis();
    }

    public static boolean o(AudioManager audioManager) {
        Object rk1;
        boolean isSpeakerphoneOn;
        AudioDeviceInfo communicationDevice;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                communicationDevice = audioManager.getCommunicationDevice();
                isSpeakerphoneOn = false;
                if (communicationDevice != null && communicationDevice.getType() == 2) {
                    isSpeakerphoneOn = true;
                }
            } else {
                isSpeakerphoneOn = audioManager.isSpeakerphoneOn();
            }
            rk1 = Boolean.valueOf(isSpeakerphoneOn);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static String y(A42 a42) {
        if (a42.b()) {
            return "";
        }
        int i = a42.c;
        if (i == 0) {
            return "Ab Boss ki baari.";
        }
        List list = S42.a;
        N32 n32 = N32.a;
        return AbstractC1815Rl1.g("Ab ", S42.m(i, N32.l(a42.a)), " ki baari (app khud phenkega).");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        switch (this.a) {
            case 0:
                return this.c;
            case 1:
                return this.c;
            case 2:
                return this.c;
            case 3:
                return this.c;
            case 4:
                return this.c;
            case 5:
                return this.c;
            case 6:
                return this.c;
            case 7:
                return this.c;
            case 8:
                return this.c;
            case 9:
                return this.c;
            default:
                return this.c;
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        switch (this.a) {
            case 0:
                List list = this.c;
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(C0573Fm2.a((String) it.next()));
                }
                return arrayList;
            case 1:
                return TK.m(C0573Fm2.a("set_alarm"), C0573Fm2.a("set_timer"), C0573Fm2.a("cancel_alarm"), C0573Fm2.a("cancel_timer"));
            case 2:
                return Collections.singletonList(C0573Fm2.a("install_apk"));
            case 3:
                return TK.m(C0573Fm2.a("export_backup"), C0573Fm2.a("backup_status"));
            case 4:
                return TK.m(C0573Fm2.a("answer_call"), C0573Fm2.a("reject_call"), C0573Fm2.a("end_call"), C0573Fm2.a("call_speaker"), C0573Fm2.a("call_history"), C0573Fm2.a("block_number"));
            case 5:
                return TK.m(C0573Fm2.a("save_contact"), C0573Fm2.a("edit_contact"));
            case 6:
                return TK.m(C0573Fm2.a("set_driving_mode"), C0573Fm2.a("get_driving_mode"));
            case 7:
                return TK.m(C0573Fm2.a("unlock_phone"), C0573Fm2.a("get_lock_state"));
            case 8:
                return Collections.singletonList(C0573Fm2.a("get_now_playing"));
            case 9:
                return TK.m(C0573Fm2.a("spotify_play"), C0573Fm2.a("recent_songs"));
            default:
                return TK.m(C0573Fm2.a("get_current_time"), C0573Fm2.a("show_alarms"), C0573Fm2.a("add_calendar_event"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:156:0x0415. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:177:0x043d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:359:0x081a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:452:0x0a5f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0a94  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e7  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        K42 k42;
        int i;
        P42 p42;
        JSONObject s;
        String str2;
        String str3;
        C1162Le c1162Le;
        int i2;
        P42 p422;
        InterfaceC4799iL0 interfaceC4799iL0;
        JSONObject s2;
        String g;
        C1849Ru c1849Ru;
        C5688lu c5688lu;
        JSONObject i3;
        String str4;
        String str5;
        List m0;
        boolean z;
        JSONObject s3;
        String str6 = str;
        JSONObject jSONObject2 = jSONObject;
        switch (this.a) {
            case 0:
                if (cs instanceof K42) {
                    k42 = (K42) cs;
                    int i4 = k42.V;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        k42.V = i4 - Integer.MIN_VALUE;
                        Object obj = k42.T;
                        Object obj2 = EnumC7579tT.N;
                        i = k42.V;
                        if (i != 0) {
                            LX2.c(obj);
                            N32 n32 = N32.a;
                            k42.Q = this;
                            k42.R = str6;
                            k42.S = jSONObject2;
                            k42.V = 1;
                            if (n32.c(this.b, k42) == obj2) {
                                return obj2;
                            }
                            p42 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2 && i != 3 && i != 4 && i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                LX2.c(obj);
                                return obj;
                            }
                            JSONObject jSONObject3 = k42.S;
                            String str7 = k42.R;
                            p42 = k42.Q;
                            LX2.c(obj);
                            jSONObject2 = jSONObject3;
                            str6 = str7;
                        }
                        switch (str6.hashCode()) {
                            case -1913667970:
                                if (str6.equals("snakes_status")) {
                                    k42.Q = null;
                                    k42.R = null;
                                    k42.S = null;
                                    k42.V = 4;
                                    obj = p42.v(k42);
                                    if (obj == obj2) {
                                        return obj2;
                                    }
                                    return obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                            case 467223515:
                                if (str6.equals("snakes_quit")) {
                                    k42.Q = null;
                                    k42.R = null;
                                    k42.S = null;
                                    k42.V = 5;
                                    obj = p42.q(k42);
                                    if (obj == obj2) {
                                        return obj2;
                                    }
                                    return obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                            case 467247625:
                                if (str6.equals("snakes_roll")) {
                                    k42.Q = null;
                                    k42.R = null;
                                    k42.S = null;
                                    k42.V = 3;
                                    obj = p42.r(jSONObject2, k42);
                                    if (obj == obj2) {
                                        return obj2;
                                    }
                                    return obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                            case 1600836694:
                                if (str6.equals("snakes_start")) {
                                    k42.Q = null;
                                    k42.R = null;
                                    k42.S = null;
                                    k42.V = 2;
                                    obj = p42.s(jSONObject2, k42);
                                    if (obj == obj2) {
                                        return obj2;
                                    }
                                    return obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                        }
                    }
                }
                k42 = new K42(this, cs);
                Object obj3 = k42.T;
                Object obj22 = EnumC7579tT.N;
                i = k42.V;
                if (i != 0) {
                }
                switch (str6.hashCode()) {
                    case -1913667970:
                        break;
                    case 467223515:
                        break;
                    case 467247625:
                        break;
                    case 1600836694:
                        break;
                }
            case 1:
                int hashCode = str.hashCode();
                Context context = this.b;
                switch (hashCode) {
                    case -1493317556:
                        if (str6.equals("cancel_alarm")) {
                            return j(jSONObject2.has("hour") ? new Integer(jSONObject2.getInt("hour")) : null, jSONObject2.optInt("minute", 0), jSONObject2.optString("label"), jSONObject2.optBoolean("all", false), cs);
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                    case -1475848896:
                        if (str6.equals("cancel_timer")) {
                            Intent intent = new Intent("android.intent.action.DISMISS_TIMER");
                            intent.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                            intent.addFlags(268435456);
                            try {
                                context.startActivity(intent);
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("success", true);
                                jSONObject4.put("message", "Timer band kar diya ⏹️");
                                return jSONObject4;
                            } catch (Exception e) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Timer band nahi kar payi (", e.getMessage(), ")."), false);
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                    case 915228724:
                        if (str6.equals("set_alarm")) {
                            int i5 = jSONObject2.getInt("hour");
                            int optInt = jSONObject2.optInt("minute", 0);
                            String optString = jSONObject2.optString("label");
                            if (i5 < 0 || i5 >= 24 || optInt < 0 || optInt >= 60) {
                                return AbstractC8195vw.s("success", "message", "Time galat hai — hour 0-23 aur minute 0-59 hona chahiye.", false);
                            }
                            Intent intent2 = new Intent("android.intent.action.SET_ALARM");
                            intent2.putExtra("android.intent.extra.alarm.HOUR", i5);
                            intent2.putExtra("android.intent.extra.alarm.MINUTES", optInt);
                            intent2.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                            if (!AbstractC2396Xa2.p(optString)) {
                                intent2.putExtra("android.intent.extra.alarm.MESSAGE", optString);
                            }
                            intent2.addFlags(268435456);
                            try {
                                context.startActivity(intent2);
                                String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(optInt)}, 2));
                                if (!AbstractC2396Xa2.p(optString)) {
                                    str2 = " — \"" + optString + "\"";
                                } else {
                                    str2 = "";
                                }
                                String str8 = "Alarm laga diya " + format + " baje" + str2 + " ⏰" + (w(i5, optString, optInt) ? " Us time main bhi khud uth ke Boss ko awaaz de ke uthaungi — ye bhi bata do." : "");
                                s = new JSONObject();
                                s.put("success", true);
                                s.put("message", str8);
                            } catch (Exception e2) {
                                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Clock app nahi mili alarm set karne ke liye (", e2.getMessage(), ")."), false);
                            }
                            return s;
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                    case 932697384:
                        if (str6.equals("set_timer")) {
                            int i6 = jSONObject2.getInt("minutes");
                            String optString2 = jSONObject2.optString("label");
                            if (i6 <= 0) {
                                return AbstractC8195vw.s("success", "message", "Timer ke liye minutes 0 se zyada hone chahiye.", false);
                            }
                            Intent intent3 = new Intent("android.intent.action.SET_TIMER");
                            intent3.putExtra("android.intent.extra.alarm.LENGTH", i6 * 60);
                            intent3.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                            if (!AbstractC2396Xa2.p(optString2)) {
                                intent3.putExtra("android.intent.extra.alarm.MESSAGE", optString2);
                            }
                            intent3.addFlags(268435456);
                            try {
                                context.startActivity(intent3);
                                if (!AbstractC2396Xa2.p(optString2)) {
                                    str3 = " — \"" + optString2 + "\"";
                                } else {
                                    str3 = "";
                                }
                                String str9 = i6 + " minute ka timer chalu kar diya" + str3 + " ⏳";
                                s = new JSONObject();
                                s.put("success", true);
                                s.put("message", str9);
                                return s;
                            } catch (Exception e3) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Clock app nahi mili timer set karne ke liye (", e3.getMessage(), ")."), false);
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                    default:
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                }
            case 2:
                if (cs instanceof C1162Le) {
                    c1162Le = (C1162Le) cs;
                    int i7 = c1162Le.T;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c1162Le.T = i7 - Integer.MIN_VALUE;
                        Object obj4 = c1162Le.R;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i2 = c1162Le.T;
                        if (i2 != 0) {
                            LX2.c(obj4);
                            if (!TX2.b(str6, "install_apk")) {
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str6), false);
                            }
                            String optString3 = jSONObject2.optString("path");
                            if (AbstractC2396Xa2.p(optString3)) {
                                optString3 = jSONObject2.optString("file");
                            }
                            UG ug = UG.W;
                            c1162Le.Q = this;
                            c1162Le.T = 1;
                            obj4 = ug.K(c1162Le, this.b, optString3);
                            if (obj4 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            p422 = this;
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p422 = c1162Le.Q;
                            LX2.c(obj4);
                        }
                        interfaceC4799iL0 = (InterfaceC4799iL0) obj4;
                        p422.getClass();
                        if (!(interfaceC4799iL0 instanceof C3795eL0)) {
                            C3795eL0 c3795eL0 = (C3795eL0) interfaceC4799iL0;
                            s2 = AbstractC8195vw.s("success", "message", AT0.i("'", c3795eL0.a.d, "' ka install screen khul gaya hai (phone pe dikh raha hai)", c3795eL0.b ? " - ye version pehle se installed tha, to ye dobara install hoga" : "", ". User ko bolo: 'Install' dabao. Install ho gaya ya nahi, ye abhi pata nahi - user ke dabane ke baad `install_apk` dobara isi path se chalao, tabhi 'install ho gaya' bolna."), true);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                        } else if (interfaceC4799iL0 instanceof C3545dL0) {
                            C3545dL0 c3545dL0 = (C3545dL0) interfaceC4799iL0;
                            s2 = AbstractC8195vw.s("success", "message", AT0.i("Maya app abhi saamne nahi hai, isliye install screen seedha nahi khul sakti. Phone ke notification me '", c3545dL0.a.d, "' ke liye 'Install' aaya hai - user us pe tap kare, phir Install dabaye.", c3545dL0.b ? " (Ye version pehle se installed hai.)" : "", " Install screen khul gayi, aisa mat bolna. Baad me `install_apk` dobara chalao to pata chalega install hua ya nahi."), true);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                        } else if (interfaceC4799iL0 instanceof C3294cL0) {
                            String str10 = ((C3294cL0) interfaceC4799iL0).a.a;
                            s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Install screen khuli hi nahi (phone ne rok di). Ye mat bolna ki khul gayi. User ko bolo: Files app -> Download -> ", AbstractC1564Pa2.j0(str10, '/', str10), " pe tap karke Install dabao."), false);
                            if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                s2.put("_reason", "blocked_by_os");
                            }
                        } else if (interfaceC4799iL0 instanceof WK0) {
                            String str11 = ((WK0) interfaceC4799iL0).a.a;
                            s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Maya app abhi saamne nahi hai aur uski notifications band hain, isliye install screen nahi khul sakti - kuch nahi khula hai. User ko bolo: Maya app kholo, phir 'install screen kholo' bolo (ya Files app -> Download -> ", AbstractC1564Pa2.j0(str11, '/', str11), " -> Install)."), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                        } else {
                            if (interfaceC4799iL0 instanceof ZK0) {
                                s2 = AbstractC8195vw.s("success", "message", ((ZK0) interfaceC4799iL0).a ? "Maya ko 'install unknown apps' ki permission chahiye - uski settings screen khul gayi hai. User ko bolo: 'Allow from this source' on karo aur wapas aao. Phir `install_apk` dobara chalao." : "Maya ko 'install unknown apps' ki permission chahiye. User ko bolo: Maya app kholo (ya notification me Install pe tap karo, wahan Settings aayega) aur 'Allow from this source' on karo. Phir `install_apk` dobara chalao. Install screen abhi khuli nahi hai.", false);
                                if (!AbstractC2396Xa2.p("needs_permission")) {
                                    s2.put("_reason", "needs_permission");
                                }
                            } else if (interfaceC4799iL0 instanceof YK0) {
                                C0018Ae c0018Ae = ((YK0) interfaceC4799iL0).a;
                                String str12 = c0018Ae.d;
                                StringBuilder g2 = AbstractC8232w42.g("'", str12, "' phone me install ho gaya hai (version ");
                                g2.append(c0018Ae.c);
                                g2.append(", phone ne confirm kiya). User app drawer me '");
                                g2.append(str12);
                                g2.append("' khol sakta hai.");
                                s2 = AbstractC8195vw.s("success", "message", g2.toString(), true);
                            } else if (interfaceC4799iL0 instanceof C4297gL0) {
                                C4297gL0 c4297gL0 = (C4297gL0) interfaceC4799iL0;
                                boolean z2 = c4297gL0.b;
                                C0018Ae c0018Ae2 = c4297gL0.a;
                                s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(z2 ? AbstractC1815Rl1.g("'", c0018Ae2.d, "' ka Install abhi notification me hai - user us pe tap kare, phir Install dabaye. ") : AbstractC1815Rl1.g("Install screen abhi khuli hai, '", c0018Ae2.d, "' abhi install nahi hua. User wahan 'Install' dabaye. "), "Abhi install nahi hua hai; baad me `install_apk` dobara chalao."), true);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s2.put("_reason", "needs_input");
                                }
                            } else if (interfaceC4799iL0 instanceof VK0) {
                                VK0 vk0 = (VK0) interfaceC4799iL0;
                                boolean z3 = vk0.b;
                                C0018Ae c0018Ae3 = vk0.a;
                                s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(z3 ? AbstractC1815Rl1.g("'", c0018Ae3.d, "' abhi install NAHI hua (notification wala Install nahi dabaya gaya). ") : AbstractC1815Rl1.g("User install screen se wapas aa gaya aur '", c0018Ae3.d, "' install NAHI hua. "), "Poochho: install screen dobara kholun? Haan bole to `install_apk` dobara chalao."), false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s2.put("_reason", "needs_input");
                                }
                            } else if (interfaceC4799iL0 instanceof C3044bL0) {
                                s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye file phone pe nahi mili: ", ((C3044bL0) interfaceC4799iL0).a, ". Pehle APK sahi jagah copy karo (jaise `cp app/build/outputs/apk/debug/app-debug.apk /sdcard/Download/<naam>.apk`), phir dobara."), false);
                                if (!AbstractC2396Xa2.p("not_found")) {
                                    s2.put("_reason", "not_found");
                                }
                            } else if (interfaceC4799iL0 instanceof C2793aL0) {
                                s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye APK file nahi hai (ya adhoori/kharab hai): ", ((C2793aL0) interfaceC4799iL0).a, ". Build dobara karke sahi .apk do."), false);
                                if (!AbstractC2396Xa2.p("not_found")) {
                                    s2.put("_reason", "not_found");
                                }
                            } else if (interfaceC4799iL0 instanceof C4046fL0) {
                                s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Is jagah ki file install nahi kar sakti: ", ((C4046fL0) interfaceC4799iL0).a, ". APK /sdcard/Download me copy karo, phir uska path do."), false);
                            } else if (interfaceC4799iL0 instanceof C4548hL0) {
                                C4548hL0 c4548hL0 = (C4548hL0) interfaceC4799iL0;
                                int C = AbstractC8195vw.C(c4548hL0.b);
                                String str13 = c4548hL0.a;
                                if (C == 0) {
                                    g = AbstractC1815Rl1.g("File padh nahi paayi: ", str13, ". User ko bolo: Files app -> Download -> file pe tap -> Install.");
                                } else if (C == 1) {
                                    g = AbstractC1815Rl1.g("Termux ne file share nahi ki (", str13, "). Termux me `allow-external-apps = true` hona chahiye (termux_status batayega), aur /sdcard ki file ke liye Termux ko storage permission (`termux-setup-storage`). Ye theek karke dobara chalao; tab tak raasta: Files app -> Download -> file pe tap -> Install.");
                                } else if (C == 2) {
                                    g = "Ye APK bahut bada hai (300 MB se zyada) - yahan se install nahi hoga.";
                                } else if (C == 3) {
                                    g = "Phone me jagah nahi hai, APK copy nahi ho paaya. Thodi jagah khali karke dobara.";
                                } else {
                                    if (C != 4) {
                                        throw new RuntimeException();
                                    }
                                    g = "App me andar ki dikkat se install screen nahi khuli. User ko bolo: Files app -> Download -> file pe tap -> Install.";
                                }
                                String str14 = c4548hL0.b != 2 ? "error" : "needs_permission";
                                s2 = AbstractC8195vw.s("success", "message", g, false);
                                if (!AbstractC2396Xa2.p(str14)) {
                                    s2.put("_reason", str14);
                                }
                            } else {
                                if (!TX2.b(interfaceC4799iL0, XK0.a)) {
                                    throw new RuntimeException();
                                }
                                s2 = AbstractC8195vw.s("success", "message", "Kaunsi APK? Path do, jaise /sdcard/Download/<naam>.apk.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s2.put("_reason", "needs_input");
                                }
                            }
                        }
                        return s2;
                    }
                }
                c1162Le = new C1162Le(this, cs);
                Object obj42 = c1162Le.R;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i2 = c1162Le.T;
                if (i2 != 0) {
                }
                interfaceC4799iL0 = (InterfaceC4799iL0) obj42;
                p422.getClass();
                if (!(interfaceC4799iL0 instanceof C3795eL0)) {
                }
                return s2;
            case 3:
                return KX2.h(AbstractC7349sY.b, new C2341Wn(null, this, str6), cs);
            case 4:
                if (cs instanceof C1849Ru) {
                    c1849Ru = (C1849Ru) cs;
                    int i8 = c1849Ru.S;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c1849Ru.S = i8 - Integer.MIN_VALUE;
                        Object obj5 = c1849Ru.Q;
                        Object obj6 = EnumC7579tT.N;
                        switch (c1849Ru.S) {
                            case 0:
                                LX2.c(obj5);
                                int hashCode2 = str.hashCode();
                                Context context2 = this.b;
                                switch (hashCode2) {
                                    case -1006319693:
                                        if (str6.equals("call_history")) {
                                            int optInt2 = jSONObject2.optInt("count", 5);
                                            String optString4 = jSONObject2.optString("type");
                                            c1849Ru.S = 5;
                                            obj5 = h(optInt2, c1849Ru, optString4);
                                            if (obj5 == obj6) {
                                                return obj6;
                                            }
                                            return obj5;
                                        }
                                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Unknown call action: ".concat(str6), false);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                            return s4;
                                        }
                                        s4.put("_reason", "not_found");
                                        return s4;
                                    case -743290053:
                                        if (str6.equals("block_number")) {
                                            String optString5 = jSONObject2.optString("number_or_name");
                                            if (AbstractC2396Xa2.p(optString5)) {
                                                optString5 = jSONObject2.optString("number");
                                            }
                                            c1849Ru.S = 6;
                                            obj5 = f(optString5, c1849Ru);
                                            if (obj5 == obj6) {
                                                return obj6;
                                            }
                                            return obj5;
                                        }
                                        JSONObject s42 = AbstractC8195vw.s("success", "message", "Unknown call action: ".concat(str6), false);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                        }
                                        break;
                                    case -312010177:
                                        if (str6.equals("answer_call")) {
                                            C6438ou c6438ou = C6438ou.a;
                                            String c = C8266wD0.c(3, 0L);
                                            EnumC0710Gv enumC0710Gv = c != null ? AbstractC0814Hv.a(c).a : null;
                                            EnumC0710Gv enumC0710Gv2 = EnumC0710Gv.P;
                                            if (enumC0710Gv == null || enumC0710Gv == enumC0710Gv2) {
                                                if (jSONObject2.has("speaker")) {
                                                    enumC0710Gv = jSONObject2.optBoolean("speaker") ? EnumC0710Gv.N : EnumC0710Gv.O;
                                                } else {
                                                    enumC0710Gv = enumC0710Gv2;
                                                }
                                            }
                                            c1849Ru.S = 1;
                                            obj5 = c6438ou.a(context2, enumC0710Gv, c1849Ru);
                                            if (obj5 == obj6) {
                                                return obj6;
                                            }
                                            c5688lu = (C5688lu) obj5;
                                            i3 = IB0.i("success", c5688lu.a);
                                            i3.put("message", c5688lu.b);
                                            str4 = c5688lu.c;
                                            if (str4 == null && !AbstractC2396Xa2.p(str4)) {
                                                i3.put("_reason", str4);
                                                return i3;
                                            }
                                        }
                                        JSONObject s422 = AbstractC8195vw.s("success", "message", "Unknown call action: ".concat(str6), false);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                        }
                                        break;
                                    case 353190686:
                                        if (str6.equals("call_speaker")) {
                                            c1849Ru.S = 4;
                                            obj5 = i(jSONObject2, c1849Ru);
                                            if (obj5 == obj6) {
                                                return obj6;
                                            }
                                            return obj5;
                                        }
                                        JSONObject s4222 = AbstractC8195vw.s("success", "message", "Unknown call action: ".concat(str6), false);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                        }
                                        break;
                                    case 1331833598:
                                        if (str6.equals("reject_call")) {
                                            C6438ou c6438ou2 = C6438ou.a;
                                            c1849Ru.S = 2;
                                            obj5 = c6438ou2.e(c1849Ru, context2, true);
                                            if (obj5 == obj6) {
                                                return obj6;
                                            }
                                            c5688lu = (C5688lu) obj5;
                                            i3 = IB0.i("success", c5688lu.a);
                                            i3.put("message", c5688lu.b);
                                            str4 = c5688lu.c;
                                            return str4 == null ? i3 : i3;
                                        }
                                        JSONObject s42222 = AbstractC8195vw.s("success", "message", "Unknown call action: ".concat(str6), false);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                        }
                                        break;
                                    case 1725037378:
                                        if (str6.equals("end_call")) {
                                            C6438ou c6438ou3 = C6438ou.a;
                                            c1849Ru.S = 3;
                                            obj5 = c6438ou3.e(c1849Ru, context2, false);
                                            if (obj5 == obj6) {
                                                return obj6;
                                            }
                                            c5688lu = (C5688lu) obj5;
                                            i3 = IB0.i("success", c5688lu.a);
                                            i3.put("message", c5688lu.b);
                                            str4 = c5688lu.c;
                                            if (str4 == null) {
                                            }
                                        }
                                        JSONObject s422222 = AbstractC8195vw.s("success", "message", "Unknown call action: ".concat(str6), false);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                        }
                                        break;
                                    default:
                                        JSONObject s4222222 = AbstractC8195vw.s("success", "message", "Unknown call action: ".concat(str6), false);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                        }
                                        break;
                                }
                            case 1:
                                LX2.c(obj5);
                                c5688lu = (C5688lu) obj5;
                                i3 = IB0.i("success", c5688lu.a);
                                i3.put("message", c5688lu.b);
                                str4 = c5688lu.c;
                                if (str4 == null) {
                                }
                                break;
                            case 2:
                                LX2.c(obj5);
                                c5688lu = (C5688lu) obj5;
                                i3 = IB0.i("success", c5688lu.a);
                                i3.put("message", c5688lu.b);
                                str4 = c5688lu.c;
                                if (str4 == null) {
                                }
                                break;
                            case 3:
                                LX2.c(obj5);
                                c5688lu = (C5688lu) obj5;
                                i3 = IB0.i("success", c5688lu.a);
                                i3.put("message", c5688lu.b);
                                str4 = c5688lu.c;
                                if (str4 == null) {
                                }
                                break;
                            case 4:
                            case 5:
                            case 6:
                                LX2.c(obj5);
                                return obj5;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                c1849Ru = new C1849Ru(this, cs);
                Object obj52 = c1849Ru.Q;
                Object obj62 = EnumC7579tT.N;
                switch (c1849Ru.S) {
                }
            case 5:
                return KX2.h(AbstractC7349sY.b, new C4571hR(str6, this, jSONObject2, null), cs);
            case 6:
                if (!TX2.b(str6, "set_driving_mode")) {
                    return TX2.b(str6, "get_driving_mode") ? u(cs) : AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str6), false);
                }
                C0767Hj0 c0767Hj0 = C6719q10.c;
                Context context3 = this.b;
                C6719q10 D = c0767Hj0.D(context3);
                boolean optBoolean = jSONObject2.optBoolean("on", true);
                String k = AbstractC8195vw.k("message", jSONObject2);
                if (k.length() > 0) {
                    D.c(k);
                }
                D.b(optBoolean);
                AbstractC5297kK2.d(context3);
                return optBoolean ? AbstractC8195vw.s("success", "message", "Driving mode ON. Ab har incoming call apne aap kat jayega, caller ko SMS chala jayega, aur main bata dungi kiska call tha. Ye 1 ghante baad apne aap band ho jayega. Boss ko saaf bata do ki agle 1 ghante tak (ya jab tak wo band karne na bolein) koi call nahi aayega, aur zyada der chahiye to dobara on karna hoga.", true) : AbstractC8195vw.s("success", "message", "Driving mode OFF. Ab calls normal aayenge.", true);
            case 7:
                if (TX2.b(str6, "unlock_phone")) {
                    return z(cs);
                }
                if (!TX2.b(str6, "get_lock_state")) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str6), false);
                }
                Context context4 = this.b;
                boolean c2 = WZ2.c(context4);
                boolean d2 = WZ2.d(context4);
                boolean e4 = WZ2.e(context4);
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                if (e4) {
                    if (C0900Iq1.i(context4)) {
                        if (c0900Iq1.h(context4)) {
                            str5 = "armed — Maya can draw it herself";
                        } else if (c0900Iq1.j(context4)) {
                            str5 = "on, but auto-draw is paused for a few minutes after repeated failures";
                        } else if (c0900Iq1.f(context4)) {
                            str5 = "saved but switched off";
                        }
                    }
                    str5 = "not set up";
                } else {
                    str5 = "not needed";
                }
                String str15 = (WZ2.c(context4) || !WZ2.d(context4)) ? !WZ2.e(context4) ? "bas screen on karni hai" : c0900Iq1.b(context4) ? "main khud try karungi, warna tumhara fingerprint" : "tumhara fingerprint ya PIN chahiye" : "khula hai";
                StringBuilder sb = new StringBuilder("Locked: ");
                sb.append(c2);
                sb.append(", screen on: ");
                sb.append(d2);
                sb.append(", PIN/pattern set: ");
                sb.append(e4);
                sb.append(", Maya's pattern unlock: ");
                sb.append(str5);
                sb.append(". Screen chalane ke liye: ");
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, str15, "."), true);
            case 8:
                return k(str, jSONObject, cs);
            case 9:
                boolean b = TX2.b(str6, "spotify_play");
                Context context5 = this.b;
                C0779Hm0 c0779Hm0 = C3455cz1.f;
                if (!b) {
                    if (!TX2.b(str6, "recent_songs")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str6), false);
                    }
                    C3455cz1 g3 = c0779Hm0.g(context5);
                    synchronized (g3.c) {
                        m0 = SK.m0(20, g3.f());
                    }
                    return AbstractC8195vw.s("success", "message", m0.isEmpty() ? "Abhi tak koi gaana history me nahi hai." : SK.R(SK.f0(m0), "\n", null, null, new C7147rk(new SimpleDateFormat("dd MMM HH:mm", Locale.getDefault()), 3), 30), true);
                }
                String string = jSONObject2.getString("query");
                c0779Hm0.g(context5).a(string, "", "spotify");
                if (!AbstractC2396Xa2.p(string)) {
                    Intent intent4 = new Intent("android.media.action.MEDIA_PLAY_FROM_SEARCH");
                    intent4.putExtra("query", string);
                    intent4.putExtra("android.intent.extra.focus", "vnd.android.cursor.item/*");
                    intent4.setPackage("com.spotify.music");
                    intent4.addFlags(268435456);
                    try {
                        context5.startActivity(intent4);
                        z = true;
                    } catch (Exception unused) {
                    }
                    if (!z) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Spotify pe '", string, "' chalu kar diya 🎧"), true);
                    }
                    try {
                        try {
                            context5.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("spotify:search:" + Uri.encode(string))).setPackage("com.spotify.music").addFlags(268435456));
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("success", true);
                            jSONObject5.put("message", "Spotify pe '" + string + "' khol diya 🎧 — gaana tap karke chala lo.");
                            return jSONObject5;
                        } catch (Exception unused2) {
                            context5.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://open.spotify.com/search/" + Uri.encode(string))).addFlags(268435456));
                            String str16 = "Spotify app nahi mila, web pe '" + string + "' khol diya 🎧";
                            s3 = new JSONObject();
                            s3.put("success", true);
                            s3.put("message", str16);
                            return s3;
                        }
                    } catch (Exception e5) {
                        s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Spotify khol nahi paya (", e5.getMessage(), ")."), false);
                        return s3;
                    }
                }
                z = false;
                if (!z) {
                }
            default:
                int hashCode3 = str.hashCode();
                if (hashCode3 != -1650169417) {
                    if (hashCode3 != 16780228) {
                        if (hashCode3 == 1743636508 && str6.equals("get_current_time")) {
                            String obj7 = AbstractC1564Pa2.s0(jSONObject2.optString("timezone", "")).toString();
                            TimeZone timeZone = obj7.length() == 0 ? TimeZone.getDefault() : TimeZone.getTimeZone(obj7);
                            if (obj7.length() > 0 && TX2.b(timeZone.getID(), "GMT") && !obj7.equalsIgnoreCase("GMT") && !obj7.equalsIgnoreCase("UTC")) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", obj7, "' timezone samajh nahi aaya — sahi naam do (jaise 'Asia/Kolkata')."), false);
                            }
                            Date date = new Date();
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm a", Locale.getDefault());
                            simpleDateFormat.setTimeZone(timeZone);
                            String format2 = simpleDateFormat.format(date);
                            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                            simpleDateFormat2.setTimeZone(timeZone);
                            String format3 = simpleDateFormat2.format(date);
                            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault());
                            simpleDateFormat3.setTimeZone(timeZone);
                            String format4 = simpleDateFormat3.format(date);
                            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(date), 0);
                            StringBuilder o = AbstractC8195vw.o("EXACT abhi ka time", obj7.length() != 0 ? AbstractC1815Rl1.g(" (", obj7, ")") : "", ": ", format2, " — ");
                            AbstractC3637di0.o(o, format4, ". [24h: ", format3, ", ");
                            return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(o, displayName, "]. Ye phone ki ghadi se live liya hai; system prompt wala time purana ho chuka hai. Bolte waqt sirf ghanta-minute naturally bolo, seconds mat bolo."), true);
                        }
                    } else if (str6.equals("show_alarms")) {
                        return t(new Intent("android.intent.action.SHOW_ALARMS"), "Alarms khol diye.");
                    }
                } else if (str6.equals("add_calendar_event")) {
                    String string2 = jSONObject2.getString("title");
                    int optInt3 = jSONObject2.optInt("start_in_minutes", 60);
                    int optInt4 = jSONObject2.optInt("duration_minutes", 60);
                    String optString6 = jSONObject2.optString("description", "");
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(12, optInt3);
                    long timeInMillis = calendar.getTimeInMillis();
                    if (optInt4 < 1) {
                        optInt4 = 1;
                    }
                    Intent intent5 = new Intent("android.intent.action.INSERT");
                    intent5.setData(CalendarContract.Events.CONTENT_URI);
                    intent5.putExtra("title", string2);
                    intent5.putExtra("beginTime", timeInMillis);
                    intent5.putExtra("endTime", (optInt4 * 60000) + timeInMillis);
                    if (!AbstractC2396Xa2.p(optString6)) {
                        intent5.putExtra("description", optString6);
                    }
                    intent5.addFlags(268435456);
                    return t(intent5, "Calendar event '" + string2 + "' bana diya — save kar do.");
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(AudioManager audioManager, boolean z, long j, CS cs) {
        C1122Ku c1122Ku;
        EnumC7579tT enumC7579tT;
        int i;
        long elapsedRealtime;
        P42 p42;
        if (cs instanceof C1122Ku) {
            c1122Ku = (C1122Ku) cs;
            int i2 = c1122Ku.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1122Ku.W = i2 - Integer.MIN_VALUE;
                Object obj = c1122Ku.U;
                enumC7579tT = EnumC7579tT.N;
                i = c1122Ku.W;
                if (i != 0) {
                    LX2.c(obj);
                    elapsedRealtime = SystemClock.elapsedRealtime() + j;
                    p42 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = c1122Ku.T;
                    boolean z2 = c1122Ku.S;
                    AudioManager audioManager2 = c1122Ku.R;
                    p42 = c1122Ku.Q;
                    LX2.c(obj);
                    elapsedRealtime = j2;
                    z = z2;
                    audioManager = audioManager2;
                }
                do {
                    p42.getClass();
                    if (o(audioManager) != z) {
                        return Boolean.TRUE;
                    }
                    if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        return Boolean.FALSE;
                    }
                    c1122Ku.Q = p42;
                    c1122Ku.R = audioManager;
                    c1122Ku.S = z;
                    c1122Ku.T = elapsedRealtime;
                    c1122Ku.W = 1;
                } while (AbstractC4040fJ2.d(150L, c1122Ku) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c1122Ku = new C1122Ku(this, cs);
        Object obj2 = c1122Ku.U;
        enumC7579tT = EnumC7579tT.N;
        i = c1122Ku.W;
        if (i != 0) {
        }
        do {
            p42.getClass();
            if (o(audioManager) != z) {
            }
        } while (AbstractC4040fJ2.d(150L, c1122Ku) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0118 A[Catch: all -> 0x011b, TryCatch #1 {all -> 0x011b, blocks: (B:15:0x010c, B:17:0x0118, B:19:0x0120), top: B:14:0x010c }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0120 A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #1 {all -> 0x011b, blocks: (B:15:0x010c, B:17:0x0118, B:19:0x0120), top: B:14:0x010c }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(String str, CS cs) {
        C1225Lu c1225Lu;
        int i;
        P42 p42;
        String str2;
        P42 p422;
        String str3;
        Object rk1;
        Intent intent;
        Object rk12;
        boolean z;
        String str4;
        AbstractC4320gR abstractC4320gR;
        if (cs instanceof C1225Lu) {
            c1225Lu = (C1225Lu) cs;
            int i2 = c1225Lu.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1225Lu.U = i2 - Integer.MIN_VALUE;
                Object obj = c1225Lu.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1225Lu.U;
                if (i != 0) {
                    LX2.c(obj);
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    if (obj2.length() > 0) {
                        String obj3 = AbstractC1564Pa2.s0(obj2).toString();
                        if (obj3.length() != 0) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < obj3.length()) {
                                    char charAt = obj3.charAt(i3);
                                    if (!Character.isDigit(charAt) && !AbstractC1564Pa2.y("+ -()", charAt)) {
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i4 = 0;
                                    for (int i5 = 0; i5 < obj3.length(); i5++) {
                                        if (Character.isDigit(obj3.charAt(i5))) {
                                            i4++;
                                        }
                                    }
                                    if (3 <= i4 && i4 < 16) {
                                        str3 = obj2;
                                        p42 = this;
                                    }
                                }
                            }
                        }
                        LV lv = AbstractC7349sY.b;
                        C1329Mu c1329Mu = new C1329Mu(null, this, obj2);
                        c1225Lu.Q = this;
                        c1225Lu.R = obj2;
                        c1225Lu.U = 1;
                        Object h = KX2.h(lv, c1329Mu, c1225Lu);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str2 = obj2;
                        obj = h;
                        p422 = this;
                    } else {
                        p42 = this;
                        str3 = null;
                        if (str3 != null) {
                            try {
                                ((ClipboardManager) p42.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya", str3));
                            } catch (Throwable unused) {
                            }
                        }
                        try {
                            Object systemService = p42.b.getSystemService("telecom");
                            TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
                            rk1 = telecomManager != null ? telecomManager.createManageBlockedNumbersIntent() : null;
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        intent = (Intent) (rk1 instanceof RK1 ? null : rk1);
                        if (intent != null) {
                            try {
                                p42.b.startActivity(intent.addFlags(268435456));
                                rk12 = Boolean.TRUE;
                            } catch (Throwable th2) {
                                rk12 = new RK1(th2);
                            }
                            Object obj4 = Boolean.FALSE;
                            if (rk12 instanceof RK1) {
                                rk12 = obj4;
                            }
                            if (((Boolean) rk12).booleanValue()) {
                                z = true;
                                if (str3 != null || (str4 = str3.concat(" (clipboard pe copy kar diya hai, wahan paste kar do)")) == null) {
                                    str4 = "number";
                                }
                                if (!z) {
                                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Blocked numbers screen khol di. Android sirf phone ke dialer ko number block karne deta hai, isliye wahan 'Add a number' dabake ", str4, " daalo - tabhi block hoga. Maine abhi block NAHI kiya, isliye 'block ho gaya' mat bolna."), true);
                                }
                                JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Is phone pe Blocked numbers screen seedhe nahi khul payi. User Phone app > Settings > Blocked numbers me jaake ", str4, " add kar le. Maine block NAHI kiya."), false);
                                if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                    s.put("_reason", "blocked_by_os");
                                }
                                return s;
                            }
                        }
                        z = false;
                        if (str3 != null) {
                        }
                        str4 = "number";
                        if (!z) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c1225Lu.R;
                    p422 = c1225Lu.Q;
                    LX2.c(obj);
                }
                abstractC4320gR = (AbstractC4320gR) obj;
                if (!(abstractC4320gR instanceof C3568dR)) {
                    p42 = p422;
                    str3 = ((C3568dR) abstractC4320gR).a.b;
                    if (str3 != null) {
                    }
                    Object systemService2 = p42.b.getSystemService("telecom");
                    if (systemService2 instanceof TelecomManager) {
                    }
                    if (telecomManager != null) {
                    }
                    intent = (Intent) (rk1 instanceof RK1 ? null : rk1);
                    if (intent != null) {
                    }
                    z = false;
                    if (str3 != null) {
                    }
                    str4 = "number";
                    if (!z) {
                    }
                } else {
                    if (abstractC4320gR instanceof C3317cR) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AT0.i("'", str2, "' se ek se zyada contact milte hain: ", SK.R(((C3317cR) abstractC4320gR).a, "; ", null, null, C2908ao.b0, 30), ". User se pucho kaunsa block karna hai."), false);
                        if (!AbstractC2396Xa2.p("ambiguous")) {
                            s2.put("_reason", "ambiguous");
                        }
                        return s2;
                    }
                    p42 = p422;
                    str3 = null;
                    if (str3 != null) {
                    }
                    Object systemService22 = p42.b.getSystemService("telecom");
                    if (systemService22 instanceof TelecomManager) {
                    }
                    if (telecomManager != null) {
                    }
                    intent = (Intent) (rk1 instanceof RK1 ? null : rk1);
                    if (intent != null) {
                    }
                    z = false;
                    if (str3 != null) {
                    }
                    str4 = "number";
                    if (!z) {
                    }
                }
            }
        }
        c1225Lu = new C1225Lu(this, cs);
        Object obj5 = c1225Lu.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1225Lu.U;
        if (i != 0) {
        }
        abstractC4320gR = (AbstractC4320gR) obj5;
        if (!(abstractC4320gR instanceof C3568dR)) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        if (r11.equals("dialled") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dd, code lost:
    
        r11 = defpackage.EnumC5942mv.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0098, code lost:
    
        if (r11.equals("incoming") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c8, code lost:
    
        r11 = defpackage.EnumC5942mv.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
    
        if (r11.equals("outgoing") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00aa, code lost:
    
        if (r11.equals("miss") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ea, code lost:
    
        r11 = defpackage.EnumC5942mv.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b3, code lost:
    
        if (r11.equals("out") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00bc, code lost:
    
        if (r11.equals("in") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c5, code lost:
    
        if (r11.equals("received") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d1, code lost:
    
        if (r11.equals("missed") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00da, code lost:
    
        if (r11.equals("dialed") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e6, code lost:
    
        if (r11.equals("missed calls") == false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(int i, CS cs, String str) {
        C1433Nu c1433Nu;
        int i2;
        EnumC5942mv enumC5942mv;
        EnumC5942mv enumC5942mv2;
        String obj;
        List list;
        if (cs instanceof C1433Nu) {
            c1433Nu = (C1433Nu) cs;
            int i3 = c1433Nu.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1433Nu.T = i3 - Integer.MIN_VALUE;
                Object obj2 = c1433Nu.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1433Nu.T;
                EnumC5942mv enumC5942mv3 = EnumC5942mv.N;
                if (i2 != 0) {
                    LX2.c(obj2);
                    if (RQ2.b(this.b, "android.permission.READ_CALL_LOG") != 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Call history padhne ki permission (Call logs) OFF hai - Maya ki Permissions screen se 'Call logs' allow karo, phir dobara bolo.", false);
                        if (!AbstractC2396Xa2.p("needs_permission")) {
                            s.put("_reason", "needs_permission");
                        }
                        return s;
                    }
                    int l = BU2.l(i, 1, 20);
                    String lowerCase = (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                    switch (lowerCase.hashCode()) {
                        case -1842468848:
                            break;
                        case -1332085745:
                            break;
                        case -1073880421:
                            break;
                        case -808719903:
                            break;
                        case 3365:
                            break;
                        case 110414:
                            break;
                        case 3351804:
                            break;
                        case 61682540:
                            break;
                        case 92796966:
                            break;
                        case 1655021723:
                            break;
                        default:
                            enumC5942mv = enumC5942mv3;
                            break;
                    }
                    LV lv = AbstractC7349sY.b;
                    C1641Pu c1641Pu = new C1641Pu(this, l, enumC5942mv, null);
                    c1433Nu.Q = enumC5942mv;
                    c1433Nu.T = 1;
                    obj2 = KX2.h(lv, c1641Pu, c1433Nu);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    enumC5942mv2 = enumC5942mv;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enumC5942mv2 = c1433Nu.Q;
                    LX2.c(obj2);
                }
                list = (List) obj2;
                if (list != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Call history padh nahi payi.", false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s2.put("_reason", "error");
                    }
                    return s2;
                }
                if (!list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", AT0.d(list.size(), "Pichhli ", " calls (nayi pehle):\n", SK.R(list, "\n", null, null, new C1537Ou(System.currentTimeMillis(), ZoneId.systemDefault(), 0), 30)), true);
                }
                JSONObject s3 = AbstractC8195vw.s("success", "message", enumC5942mv2 == enumC5942mv3 ? "Call history khaali hai." : "Is tarah ki koi call history me nahi mili.", true);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s3.put("_reason", "nothing_to_do");
                }
                return s3;
            }
        }
        c1433Nu = new C1433Nu(this, cs);
        Object obj22 = c1433Nu.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1433Nu.T;
        EnumC5942mv enumC5942mv32 = EnumC5942mv.N;
        if (i2 != 0) {
        }
        list = (List) obj22;
        if (list != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(JSONObject jSONObject, CS cs) {
        C1745Qu c1745Qu;
        int i;
        int i2;
        int C;
        boolean z;
        AudioManager audioManager;
        Object rk1;
        boolean z2;
        boolean z3 = false;
        if (cs instanceof C1745Qu) {
            c1745Qu = (C1745Qu) cs;
            int i3 = c1745Qu.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1745Qu.S = i3 - Integer.MIN_VALUE;
                C1745Qu c1745Qu2 = c1745Qu;
                Object obj = c1745Qu2.Q;
                Object obj2 = EnumC7579tT.N;
                i = c1745Qu2.S;
                if (i == 0) {
                    if (i == 1) {
                        LX2.c(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            return AbstractC8195vw.s("success", "message", "Call speaker pe daal di.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Speaker on karne ki koshish ki, par phone ne confirm nahi kiya ki speaker on hua. User call screen pe Speaker button dabaa de.", false);
                        if (AbstractC2396Xa2.p("blocked_by_os")) {
                            return s;
                        }
                        s.put("_reason", "blocked_by_os");
                        return s;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return AbstractC8195vw.s("success", "message", "Speaker band kar diya - call ab earpiece pe hai.", true);
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Speaker band nahi ho paya - phone ne maana nahi. User call screen pe Speaker button dabaa de.", false);
                    if (AbstractC2396Xa2.p("blocked_by_os")) {
                        return s2;
                    }
                    s2.put("_reason", "blocked_by_os");
                    return s2;
                }
                LX2.c(obj);
                String c = C8266wD0.c(3, 0L);
                EnumC0710Gv enumC0710Gv = c != null ? AbstractC0814Hv.a(c).a : null;
                Boolean valueOf = jSONObject.has("on") ? Boolean.valueOf(jSONObject.optBoolean("on")) : null;
                Set set = G72.a;
                String obj3 = c != null ? AbstractC1564Pa2.s0(c).toString() : null;
                if (obj3 == null) {
                    obj3 = "";
                }
                if (obj3.length() > 0) {
                    int i4 = enumC0710Gv == null ? -1 : F72.a[enumC0710Gv.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            List d0 = AbstractC1564Pa2.d0(AbstractC5749m82.h(AbstractC5749m82.e(obj3)), new char[]{' '}, 0, 6);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj4 : d0) {
                                if (((String) obj4).length() > 0) {
                                    arrayList.add(obj4);
                                }
                            }
                            Set t0 = SK.t0(arrayList);
                            boolean z4 = t0 instanceof Collection;
                            if (!z4 || !t0.isEmpty()) {
                                Iterator it = t0.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (G72.a.contains((String) it.next())) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if (!z4 || !t0.isEmpty()) {
                                Iterator it2 = t0.iterator();
                                while (it2.hasNext()) {
                                    if (G72.b.contains((String) it2.next())) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                            z2 = false;
                            if (!z3 || z2) {
                                if (!z2 || z3) {
                                    if (!z3) {
                                        if (!z4 || !t0.isEmpty()) {
                                            Iterator it3 = t0.iterator();
                                            while (it3.hasNext()) {
                                                if (G72.c.contains((String) it3.next())) {
                                                }
                                            }
                                        }
                                        i2 = 3;
                                        C = AbstractC8195vw.C(i2);
                                        if (C != 0) {
                                            z = true;
                                        } else {
                                            if (C != 1) {
                                                if (C == 2) {
                                                    JSONObject s3 = AbstractC8195vw.s("success", "message", "User ki baat me speaker ka zikr nahi tha, isliye call ka speaker nahi chheda. (Galti se chala ho to is par kuch mat bolo.)", false);
                                                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                                        s3.put("_reason", "blocked_by_policy");
                                                    }
                                                    return s3;
                                                }
                                                if (C != 3) {
                                                    throw new RuntimeException();
                                                }
                                                JSONObject s4 = AbstractC8195vw.s("success", "message", "Speaker on karna hai ya band? 'on' true/false bhejo.", false);
                                                if (!AbstractC2396Xa2.p("needs_input")) {
                                                    s4.put("_reason", "needs_input");
                                                }
                                                return s4;
                                            }
                                            z = false;
                                        }
                                        Context context = this.b;
                                        Object systemService = context.getSystemService("audio");
                                        audioManager = !(systemService instanceof AudioManager) ? (AudioManager) systemService : null;
                                        if (audioManager != null) {
                                            JSONObject s5 = AbstractC8195vw.s("success", "message", "Audio service nahi mili.", false);
                                            if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                                s5.put("_reason", "blocked_by_os");
                                            }
                                            return s5;
                                        }
                                        try {
                                            rk1 = new Integer(audioManager.getMode());
                                        } catch (Throwable th) {
                                            rk1 = new RK1(th);
                                        }
                                        Object num = new Integer(-1);
                                        if (rk1 instanceof RK1) {
                                            rk1 = num;
                                        }
                                        int intValue = ((Number) rk1).intValue();
                                        C6438ou c6438ou = C6438ou.a;
                                        Integer f = C6438ou.f(context);
                                        Boolean valueOf2 = f != null ? Boolean.valueOf(f.intValue() == 2) : (intValue == 0 || intValue == 1) ? Boolean.FALSE : intValue != 2 ? null : Boolean.TRUE;
                                        if (!TX2.b(valueOf2, Boolean.TRUE)) {
                                            if (TX2.b(valueOf2, Boolean.FALSE)) {
                                                JSONObject s6 = AbstractC8195vw.s("success", "message", "Abhi koi phone call chal nahi rahi, isliye speaker kuch nahi badla.", false);
                                                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                                    s6.put("_reason", "nothing_to_do");
                                                }
                                                return s6;
                                            }
                                            if (valueOf2 == null) {
                                                JSONObject s7 = AbstractC8195vw.s("success", "message", "Phone ye nahi bata raha ki call chal rahi hai ya nahi ('Phone' permission off ho sakti hai), isliye speaker nahi chheda. User call screen pe Speaker button dabaa de.", false);
                                                if (!AbstractC2396Xa2.p("needs_permission")) {
                                                    s7.put("_reason", "needs_permission");
                                                }
                                                return s7;
                                            }
                                        }
                                        if (o(audioManager) == z) {
                                            JSONObject s8 = AbstractC8195vw.s("success", "message", z ? "Call pehle se speaker pe hai." : "Call pehle se earpiece pe hai, speaker band hai.", true);
                                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                                s8.put("_reason", "nothing_to_do");
                                            }
                                            return s8;
                                        }
                                        if (z) {
                                            C0398Dv c0398Dv = C0398Dv.a;
                                            C0398Dv.a(context, EnumC0710Gv.N);
                                            c1745Qu2.S = 1;
                                            obj = e(audioManager, true, 9000L, c1745Qu2);
                                            if (obj == obj2) {
                                                return obj2;
                                            }
                                            if (!((Boolean) obj).booleanValue()) {
                                            }
                                        } else {
                                            c1745Qu2.S = 2;
                                            obj = x(audioManager, c1745Qu2);
                                            if (obj == obj2) {
                                                return obj2;
                                            }
                                            if (!((Boolean) obj).booleanValue()) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i2 = 2;
                        C = AbstractC8195vw.C(i2);
                        if (C != 0) {
                        }
                        Context context2 = this.b;
                        Object systemService2 = context2.getSystemService("audio");
                        if (!(systemService2 instanceof AudioManager)) {
                        }
                        if (audioManager != null) {
                        }
                    }
                    i2 = 1;
                    C = AbstractC8195vw.C(i2);
                    if (C != 0) {
                    }
                    Context context22 = this.b;
                    Object systemService22 = context22.getSystemService("audio");
                    if (!(systemService22 instanceof AudioManager)) {
                    }
                    if (audioManager != null) {
                    }
                }
                if (!TX2.b(valueOf, Boolean.TRUE)) {
                    if (!TX2.b(valueOf, Boolean.FALSE)) {
                        if (valueOf != null) {
                            throw new RuntimeException();
                        }
                        i2 = 4;
                        C = AbstractC8195vw.C(i2);
                        if (C != 0) {
                        }
                        Context context222 = this.b;
                        Object systemService222 = context222.getSystemService("audio");
                        if (!(systemService222 instanceof AudioManager)) {
                        }
                        if (audioManager != null) {
                        }
                    }
                    i2 = 2;
                    C = AbstractC8195vw.C(i2);
                    if (C != 0) {
                    }
                    Context context2222 = this.b;
                    Object systemService2222 = context2222.getSystemService("audio");
                    if (!(systemService2222 instanceof AudioManager)) {
                    }
                    if (audioManager != null) {
                    }
                }
                i2 = 1;
                C = AbstractC8195vw.C(i2);
                if (C != 0) {
                }
                Context context22222 = this.b;
                Object systemService22222 = context22222.getSystemService("audio");
                if (!(systemService22222 instanceof AudioManager)) {
                }
                if (audioManager != null) {
                }
            }
        }
        c1745Qu = new C1745Qu(this, cs);
        C1745Qu c1745Qu22 = c1745Qu;
        Object obj5 = c1745Qu22.Q;
        Object obj22 = EnumC7579tT.N;
        i = c1745Qu22.S;
        if (i == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x02d9, code lost:
    
        if (r7 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x02db, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x02dd, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x02e8, code lost:
    
        if (defpackage.AbstractC6329oS2.b(r7, r15) != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02fa, code lost:
    
        if (defpackage.AbstractC6329oS2.b(r7, r15) != false) goto L137;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x037f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Type inference failed for: r4v5, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x013a -> B:10:0x013c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(Integer num, int i, String str, boolean z, CS cs) {
        C7245s8 c7245s8;
        int i2;
        String str2;
        long currentTimeMillis;
        boolean z2;
        String str3;
        Long l;
        Long l2;
        P42 p42;
        String str4;
        String str5;
        int i3;
        int C;
        String str6;
        JSONObject s;
        Object obj;
        C9061zO1 w;
        ArrayList arrayList;
        Object next;
        ArrayList<C8811yO1> arrayList2;
        Integer num2 = num;
        int i4 = i;
        String str7 = str;
        if (cs instanceof C7245s8) {
            c7245s8 = (C7245s8) cs;
            int i5 = c7245s8.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c7245s8.a0 = i5 - Integer.MIN_VALUE;
                Object obj2 = c7245s8.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7245s8.a0;
                String str8 = "success";
                String str9 = "message";
                if (i2 != 0) {
                    LX2.c(obj2);
                    if (num2 != null && (!new C8704xy0(0, 23, 1).e(num.intValue()) || i4 < 0 || i4 >= 60)) {
                        return AbstractC8195vw.s("success", "message", "Time galat hai — hour 0-23 aur minute 0-59 hona chahiye.", false);
                    }
                    Intent intent = new Intent("android.intent.action.DISMISS_ALARM");
                    intent.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                    intent.addFlags(268435456);
                    if (z) {
                        intent.putExtra("android.intent.extra.alarm.SEARCH_MODE", "android.all");
                        str2 = "saare alarm";
                    } else if (num2 != null) {
                        boolean z3 = num.intValue() >= 12;
                        int intValue = ((num.intValue() + 11) % 12) + 1;
                        intent.putExtra("android.intent.extra.alarm.SEARCH_MODE", "android.time");
                        intent.putExtra("android.intent.extra.alarm.HOUR", intValue);
                        intent.putExtra("android.intent.extra.alarm.MINUTES", i4);
                        intent.putExtra("android.intent.extra.alarm.IS_PM", z3);
                        str2 = String.format("%02d:%02d baje wala alarm", Arrays.copyOf(new Object[]{num2, new Integer(i4)}, 2));
                    } else if (!AbstractC2396Xa2.p(str)) {
                        intent.putExtra("android.intent.extra.alarm.SEARCH_MODE", "android.label");
                        intent.putExtra("android.intent.extra.alarm.MESSAGE", str7);
                        str2 = AbstractC1815Rl1.g("\"", str7, "\" wala alarm");
                    } else {
                        intent.putExtra("android.intent.extra.alarm.SEARCH_MODE", "android.next");
                        str2 = "agla alarm";
                    }
                    Long m = m();
                    try {
                        this.b.startActivity(intent);
                        currentTimeMillis = System.currentTimeMillis() + 2500;
                        z2 = z;
                        str3 = str2;
                        l = m;
                        l2 = l;
                        p42 = this;
                        if (System.currentTimeMillis() >= currentTimeMillis) {
                        }
                    } catch (Exception e) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Alarm band nahi kar payi (", e.getMessage(), ")."), false);
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j = c7245s8.X;
                    boolean z4 = c7245s8.W;
                    int i6 = c7245s8.V;
                    l2 = c7245s8.U;
                    String str10 = c7245s8.T;
                    String str11 = c7245s8.S;
                    Integer num3 = c7245s8.R;
                    p42 = c7245s8.Q;
                    LX2.c(obj2);
                    z2 = z4;
                    num2 = num3;
                    str3 = str10;
                    i4 = i6;
                    str7 = str11;
                    currentTimeMillis = j;
                    l = p42.m();
                    if (TX2.b(l, l2)) {
                        if (System.currentTimeMillis() >= currentTimeMillis) {
                            c7245s8.Q = p42;
                            c7245s8.R = num2;
                            c7245s8.S = str7;
                            c7245s8.T = str3;
                            c7245s8.U = l2;
                            c7245s8.V = i4;
                            c7245s8.W = z2;
                            c7245s8.X = currentTimeMillis;
                            c7245s8.a0 = 1;
                            Long l3 = l2;
                            if (AbstractC4040fJ2.d(250L, c7245s8) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            l2 = l3;
                            l = p42.m();
                            if (TX2.b(l, l2)) {
                            }
                        }
                    }
                    Long l4 = num2 != null ? new Long(n(num2.intValue(), i4)) : null;
                    boolean z5 = !z2 && num2 == null && AbstractC2396Xa2.p(str7);
                    Context context = p42.b;
                    try {
                        w = C9061zO1.e.w(context);
                        List a = w.a();
                        arrayList = new ArrayList();
                        Iterator it = a.iterator();
                        while (it.hasNext()) {
                            Object next2 = it.next();
                            Iterator it2 = it;
                            str4 = str8;
                            try {
                                if (((C8811yO1) next2).b == EnumC8561xO1.Q) {
                                    arrayList.add(next2);
                                }
                                it = it2;
                                str8 = str4;
                            } catch (Throwable th) {
                                th = th;
                                str5 = str9;
                                obj = new RK1(th);
                                if (obj instanceof RK1) {
                                }
                                i3 = ((Number) obj).intValue();
                                int i7 = 4;
                                if (z2) {
                                }
                            }
                        }
                        str4 = str8;
                    } catch (Throwable th2) {
                        th = th2;
                        str4 = str8;
                    }
                    if (arrayList.isEmpty()) {
                        str5 = "message";
                        i3 = 0;
                        int i72 = 4;
                        if (z2) {
                            if (z5) {
                                if (l2 != null) {
                                }
                                C = AbstractC8195vw.C(i72);
                                if (C == 0) {
                                }
                                if (i3 > 0) {
                                }
                                return s;
                            }
                            if (l4 != null && l2 != null) {
                                if (!AbstractC6329oS2.b(l2, l4)) {
                                    if (l2.longValue() > l4.longValue() + 60000) {
                                        i72 = 3;
                                    }
                                }
                            }
                            C = AbstractC8195vw.C(i72);
                            if (C == 0) {
                            }
                            if (i3 > 0) {
                            }
                            return s;
                        }
                        if (l2 != null) {
                        }
                        C = AbstractC8195vw.C(i72);
                        if (C == 0) {
                            str6 = str5;
                            s = AbstractC8195vw.s(str4, str6, AbstractC1815Rl1.g("Theek hai, ", str3, " band ho gaya ✅"), true);
                        } else if (C == 1) {
                            str6 = str5;
                            s = AbstractC8195vw.s(str4, str6, AbstractC1815Rl1.g("Clock app ne ", str3, " band nahi kiya — wo abhi bhi laga hua hai. Clock app khul gayi ho to wahan uska switch off karna padega; band hua bolne se pehle dekh lo."), false);
                            if (!AbstractC2396Xa2.p("alarm_still_set")) {
                                s.put("_reason", "alarm_still_set");
                            }
                        } else if (C == 2) {
                            str6 = str5;
                            s = AbstractC8195vw.s(str4, str6, "Is time ka koi alarm laga hi nahi tha, to band karne ko kuch nahi tha.", true);
                        } else {
                            if (C != 3) {
                                throw new RuntimeException();
                            }
                            str6 = str5;
                            s = AbstractC8195vw.s(str4, str6, AbstractC1815Rl1.g("Clock app ko ", str3, " band karne ko bol diya, par phone se confirm nahi ho paya ki band hua ya nahi. Clock app khul gayi ho to wahan dekh lo; 'band kar diya' mat bolna jab tak dikhe nahi."), false);
                            if (!AbstractC2396Xa2.p("alarm_unverified")) {
                                s.put("_reason", "alarm_unverified");
                            }
                        }
                        if (i3 > 0) {
                            try {
                                s.put(str6, s.optString(str6) + " (Us time ka mera wake-up call bhi hata diya.)");
                            } catch (Throwable unused) {
                            }
                        }
                        return s;
                    }
                    Calendar calendar = Calendar.getInstance();
                    try {
                        if (z2) {
                            str5 = "message";
                            arrayList2 = arrayList;
                        } else if (num2 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                Object next3 = it3.next();
                                String str12 = str9;
                                calendar.setTimeInMillis(((C8811yO1) next3).d - 20000);
                                if (calendar.get(11) == num2.intValue() && calendar.get(12) == i4) {
                                    arrayList3.add(next3);
                                }
                                str9 = str12;
                            }
                            str5 = str9;
                            arrayList2 = arrayList3;
                        } else {
                            str5 = "message";
                            if (!AbstractC2396Xa2.p(str7)) {
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    Object next4 = it4.next();
                                    if (AbstractC1564Pa2.x(((C8811yO1) next4).c, AbstractC1564Pa2.s0(str7).toString(), true)) {
                                        arrayList4.add(next4);
                                    }
                                }
                                arrayList2 = arrayList4;
                            } else {
                                Iterator it5 = arrayList.iterator();
                                if (it5.hasNext()) {
                                    next = it5.next();
                                    if (it5.hasNext()) {
                                        long j2 = ((C8811yO1) next).d;
                                        do {
                                            Object next5 = it5.next();
                                            long j3 = ((C8811yO1) next5).d;
                                            if (j2 > j3) {
                                                next = next5;
                                                j2 = j3;
                                            }
                                        } while (it5.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                arrayList2 = TK.n(next);
                            }
                        }
                        for (C8811yO1 c8811yO1 : arrayList2) {
                            w.h(c8811yO1.a, G1.h0);
                            long j4 = c8811yO1.a;
                            try {
                                ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j4 % Reader.READ_DONE), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j4), 201326592));
                            } catch (Throwable unused2) {
                            }
                        }
                        obj = Integer.valueOf(arrayList2.size());
                    } catch (Throwable th3) {
                        th = th3;
                        obj = new RK1(th);
                        if (obj instanceof RK1) {
                        }
                        i3 = ((Number) obj).intValue();
                        int i722 = 4;
                        if (z2) {
                        }
                    }
                    if (obj instanceof RK1) {
                        obj = 0;
                    }
                    i3 = ((Number) obj).intValue();
                    int i7222 = 4;
                    if (z2) {
                    }
                }
            }
        }
        c7245s8 = new C7245s8(this, cs);
        Object obj22 = c7245s8.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7245s8.a0;
        String str82 = "success";
        String str92 = "message";
        if (i2 != 0) {
        }
    }

    public JSONObject l(Intent intent, String str) {
        try {
            this.b.startActivity(intent);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", str);
            return jSONObject;
        } catch (Exception e) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Contacts app nahi khul paya: ", e.getMessage()), false);
        }
    }

    public Long m() {
        Object rk1;
        AlarmManager.AlarmClockInfo nextAlarmClock;
        try {
            Object systemService = this.b.getSystemService("alarm");
            AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
            rk1 = (alarmManager == null || (nextAlarmClock = alarmManager.getNextAlarmClock()) == null) ? null : Long.valueOf(nextAlarmClock.getTriggerTime());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (Long) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:18|19))(3:20|21|(1:23))|11|12|(1:14)(1:16)))|26|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0027, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        r5 = new defpackage.RK1(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable p(CS cs) {
        C7218s10 c7218s10;
        int i;
        if (cs instanceof C7218s10) {
            c7218s10 = (C7218s10) cs;
            int i2 = c7218s10.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7218s10.S = i2 - Integer.MIN_VALUE;
                Object obj = c7218s10.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7218s10.S;
                if (i != 0) {
                    LX2.c(obj);
                    IW1 d2 = IW1.g.d(this.b);
                    c7218s10.S = 1;
                    obj = AbstractC7070rQ2.i(d2.f, c7218s10);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Serializable rk1 = ((V41) obj).h;
                return !(rk1 instanceof RK1) ? "" : rk1;
            }
        }
        c7218s10 = new C7218s10(this, cs);
        Object obj2 = c7218s10.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7218s10.S;
        if (i != 0) {
        }
        Serializable rk12 = ((V41) obj2).h;
        if (!(rk12 instanceof RK1)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(CS cs) {
        L42 l42;
        int i;
        if (cs instanceof L42) {
            l42 = (L42) cs;
            int i2 = l42.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l42.S = i2 - Integer.MIN_VALUE;
                Object obj = l42.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = l42.S;
                if (i == 0) {
                    if (i == 1) {
                        LX2.c(obj);
                        if (!(((AbstractC4701hx1) obj) instanceof C4199fx1)) {
                            return AbstractC8195vw.s("success", "message", "Boss ne dost wali game chhod di (haar maani). Dost jeet gaye.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Game chhodne ka request nahi gaya. Boss screen pe 'Chhod do' dabayein.", false);
                        if (AbstractC2396Xa2.p("unreachable")) {
                            return s;
                        }
                        s.put("_reason", "unreachable");
                        return s;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return AbstractC8195vw.s("success", "message", "Game band kar di (koi jeeta-haara nahi gina). Nayi ke liye snakes_start.", true);
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Koi saanp-seedhi chal hi nahi rahi.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s2;
                    }
                    s2.put("_reason", "nothing_to_do");
                    return s2;
                }
                LX2.c(obj);
                C3479d42 c3479d42 = C3479d42.a;
                if (C3479d42.b()) {
                    l42.S = 1;
                    obj = C3479d42.i("room.resign", l42);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (!(((AbstractC4701hx1) obj) instanceof C4199fx1)) {
                    }
                } else {
                    N32 n32 = N32.a;
                    l42.S = 2;
                    obj = n32.j(l42);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
        }
        l42 = new L42(this, cs);
        Object obj2 = l42.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = l42.S;
        if (i == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d4, code lost:
    
        if (r11 == null) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r(JSONObject jSONObject, CS cs) {
        M42 m42;
        int i;
        P42 p42;
        Object c;
        P42 p422;
        AbstractC8478x32 abstractC8478x32;
        String str;
        if (cs instanceof M42) {
            m42 = (M42) cs;
            int i2 = m42.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m42.U = i2 - Integer.MIN_VALUE;
                Object obj = m42.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = m42.U;
                J42 j42 = d;
                if (i != 0) {
                    LX2.c(obj);
                    boolean optBoolean = jSONObject.optBoolean("by_maya", false);
                    C3479d42 c3479d42 = C3479d42.a;
                    if (C3479d42.b()) {
                        m42.U = 1;
                        obj = j42.b(optBoolean, m42);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    N32 n32 = N32.a;
                    EnumC8978z32 enumC8978z32 = EnumC8978z32.O;
                    m42.Q = this;
                    m42.U = 2;
                    obj = n32.k(enumC8978z32, optBoolean, m42);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    p42 = this;
                    AbstractC8478x32 abstractC8478x322 = (AbstractC8478x32) obj;
                    Context context = p42.b;
                    m42.Q = p42;
                    m42.R = abstractC8478x322;
                    m42.U = 3;
                    c = d.c(m42, context, "snakes");
                    if (c != enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                    }
                    if (i == 2) {
                        p42 = m42.Q;
                        LX2.c(obj);
                        AbstractC8478x32 abstractC8478x3222 = (AbstractC8478x32) obj;
                        Context context2 = p42.b;
                        m42.Q = p42;
                        m42.R = abstractC8478x3222;
                        m42.U = 3;
                        c = d.c(m42, context2, "snakes");
                        if (c != enumC7579tT) {
                            return enumC7579tT;
                        }
                        p422 = p42;
                        abstractC8478x32 = abstractC8478x3222;
                        obj = c;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC8478x32 = m42.R;
                        p422 = m42.Q;
                        LX2.c(obj);
                    }
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (!(abstractC8478x32 instanceof C8228w32)) {
                    int C = AbstractC8195vw.C(((C8228w32) abstractC8478x32).a);
                    if (C == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi saanp-seedhi nahi chal rahi. snakes_start se shuru karo (Boss se poochho kitne khiladi).", false);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s;
                        }
                        s.put("_reason", "nothing_to_do");
                        return s;
                    }
                    if (C != 1) {
                        if (C != 2) {
                            throw new RuntimeException();
                        }
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Game khatam ho chuki. Nayi ke liye snakes_start. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.", false);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s2;
                        }
                        s2.put("_reason", "nothing_to_do");
                        return s2;
                    }
                    A42 a42 = ((C8728y32) N32.e.N.getValue()).c;
                    if (a42 != null) {
                        p422.getClass();
                        str = y(a42);
                    }
                    str = "";
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi Boss ki baari nahi: ", str, " Tumhari goti app khud phenkta hai, ruko."), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s3;
                    }
                    s3.put("_reason", "needs_input");
                    return s3;
                }
                if (!(abstractC8478x32 instanceof C7978v32)) {
                    throw new RuntimeException();
                }
                C7978v32 c7978v32 = (C7978v32) abstractC8478x32;
                C3857ea2 c3857ea2 = c7978v32.a;
                StringBuilder sb = new StringBuilder();
                sb.append(c7978v32.d ? "Tumne Boss ki jagah dice phenka (app ne): " : "Boss ka dice (app ne phenka): ");
                sb.append(c3857ea2.b + " aaya. " + S42.f(c3857ea2) + ". ");
                ArrayList b = YZ2.b(c3857ea2, c7978v32.b);
                List list = c7978v32.c;
                String e = S42.e(b, c3857ea2, list);
                if (e.length() <= 0) {
                    e = null;
                }
                if (e != null) {
                    sb.append(e);
                    sb.append(' ');
                }
                boolean z = c3857ea2.i;
                if (z) {
                    sb.append(S42.c(c3857ea2.a, list));
                    sb.append(" Jeet ya haar pe dil se ek-do line bolo, aur poochho ek game aur? ");
                } else {
                    sb.append(S42.g(c3857ea2, list));
                    sb.append(' ');
                }
                sb.append(S42.l(c3857ea2.j, list));
                sb.append(' ');
                if (!z) {
                    sb.append("Ek chhoti line bolo, lambi commentary nahi. ");
                }
                p422.getClass();
                sb.append(g(booleanValue));
                sb.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                return AbstractC8195vw.s("success", "message", sb.toString(), true);
            }
        }
        m42 = new M42(this, cs);
        Object obj2 = m42.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = m42.U;
        J42 j422 = d;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        if (!(abstractC8478x32 instanceof C8228w32)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Type inference failed for: r1v5, types: [zy0, xy0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(JSONObject jSONObject, CS cs) {
        N42 n42;
        int i;
        String str;
        int intValue;
        P42 p42;
        P42 p422;
        C8728y32 c8728y32;
        P42 p423;
        Object c;
        A42 a42;
        P42 p424;
        if (cs instanceof N42) {
            n42 = (N42) cs;
            int i2 = n42.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n42.V = i2 - Integer.MIN_VALUE;
                Object obj = n42.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = n42.V;
                J42 j42 = d;
                if (i != 0) {
                    LX2.c(obj);
                    C3479d42 c3479d42 = C3479d42.a;
                    boolean b = C3479d42.b();
                    Context context = this.b;
                    if (b) {
                        n42.Q = this;
                        n42.V = 1;
                        obj = j42.c(n42, context, "play_room");
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        p423 = this;
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        p423.getClass();
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi ek dost ke saath saanp-seedhi chal rahi hai; nayi game pehle ye khatam ho ke. ", g(booleanValue), " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana."), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        }
                        return s;
                    }
                    Integer num = null;
                    if (jSONObject.has("players")) {
                        str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                        Double d2 = new Double(jSONObject.optDouble("players"));
                        if (!(!Double.isNaN(d2.doubleValue()))) {
                            d2 = null;
                        }
                        if (d2 != null) {
                            num = new Integer((int) d2.doubleValue());
                        }
                    } else {
                        str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                    }
                    boolean optBoolean = jSONObject.optBoolean("new_game", false);
                    N32 n32 = N32.a;
                    C8728y32 c8728y322 = (C8728y32) N32.e.N.getValue();
                    if (c8728y322.b && num == null && !optBoolean) {
                        n42.Q = this;
                        n42.R = c8728y322;
                        n42.V = 2;
                        obj = d.c(n42, context, "snakes");
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        p422 = this;
                        c8728y32 = c8728y322;
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        A42 a422 = c8728y32.c;
                        List list = S42.a;
                        N32 n322 = N32.a;
                        int i3 = a422.a;
                        String l = S42.l(a422, N32.l(i3));
                        p422.getClass();
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8195vw.l("Pehle se ek game chal rahi hai (", i3, " khiladi), wahi saamne khol di. ", l, " "), y(a422), " ", g(booleanValue2), str), true);
                    }
                    if (num != null && !new C8704xy0(2, 4, 1).e(num.intValue())) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Saanp-seedhi 2 se 4 khiladi me hoti hai. Boss se poochho kitne (2, 3 ya 4).", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    intValue = num != null ? num.intValue() : 2;
                    n42.Q = this;
                    n42.S = intValue;
                    n42.V = 3;
                    obj = n32.f(intValue, n42);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    p42 = this;
                    A42 a423 = (A42) obj;
                    Context context2 = p42.b;
                    n42.Q = p42;
                    n42.R = a423;
                    n42.S = intValue;
                    n42.V = 4;
                    c = d.c(n42, context2, "snakes");
                    if (c != enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        p423 = n42.Q;
                        LX2.c(obj);
                        boolean booleanValue3 = ((Boolean) obj).booleanValue();
                        p423.getClass();
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi ek dost ke saath saanp-seedhi chal rahi hai; nayi game pehle ye khatam ho ke. ", g(booleanValue3), " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana."), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s3.put("_reason", "nothing_to_do");
                        }
                        return s3;
                    }
                    if (i == 2) {
                        c8728y32 = (C8728y32) n42.R;
                        p422 = n42.Q;
                        LX2.c(obj);
                        str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                        boolean booleanValue22 = ((Boolean) obj).booleanValue();
                        A42 a4222 = c8728y32.c;
                        List list2 = S42.a;
                        N32 n3222 = N32.a;
                        int i32 = a4222.a;
                        String l2 = S42.l(a4222, N32.l(i32));
                        p422.getClass();
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8195vw.l("Pehle se ek game chal rahi hai (", i32, " khiladi), wahi saamne khol di. ", l2, " "), y(a4222), " ", g(booleanValue22), str), true);
                    }
                    if (i == 3) {
                        intValue = n42.S;
                        p42 = n42.Q;
                        LX2.c(obj);
                        str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                        A42 a4232 = (A42) obj;
                        Context context22 = p42.b;
                        n42.Q = p42;
                        n42.R = a4232;
                        n42.S = intValue;
                        n42.V = 4;
                        c = d.c(n42, context22, "snakes");
                        if (c != enumC7579tT) {
                            return enumC7579tT;
                        }
                        a42 = a4232;
                        obj = c;
                        p424 = p42;
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        intValue = n42.S;
                        a42 = (A42) n42.R;
                        p424 = n42.Q;
                        LX2.c(obj);
                        str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                    }
                }
                boolean booleanValue4 = ((Boolean) obj).booleanValue();
                String R = SK.R(BU2.v(1, intValue), ", ", null, null, RU1.d0, 30);
                String str2 = intValue <= 2 ? "yaan" : "";
                p424.getClass();
                String y = y(a42);
                String g = g(booleanValue4);
                StringBuilder l3 = AbstractC8195vw.l("Nayi saanp-seedhi shuru: ", intValue, " khiladi. Boss ki laal goti; tumhari goti", str2, ": ");
                AbstractC3637di0.o(l3, R, " (app tumhari baari khud phenkega, thoda ruk ke). Sab abhi board ke bahar (0). ", y, " Boss 'dice phenko' bolein to snakes_roll. ");
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(l3, g, str), true);
            }
        }
        n42 = new N42(this, cs);
        Object obj2 = n42.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = n42.V;
        J42 j422 = d;
        if (i != 0) {
        }
        boolean booleanValue42 = ((Boolean) obj2).booleanValue();
        String R2 = SK.R(BU2.v(1, intValue), ", ", null, null, RU1.d0, 30);
        if (intValue <= 2) {
        }
        p424.getClass();
        String y2 = y(a42);
        String g2 = g(booleanValue42);
        StringBuilder l32 = AbstractC8195vw.l("Nayi saanp-seedhi shuru: ", intValue, " khiladi. Boss ki laal goti; tumhari goti", str2, ": ");
        AbstractC3637di0.o(l32, R2, " (app tumhari baari khud phenkega, thoda ruk ke). Sab abhi board ke bahar (0). ", y2, " Boss 'dice phenko' bolein to snakes_roll. ");
        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(l32, g2, str), true);
    }

    public JSONObject t(Intent intent, String str) {
        try {
            this.b.startActivity(intent.addFlags(268435456));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", str);
            return jSONObject;
        } catch (Exception e) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye kaam karne wali app nahi mili (", e.getMessage(), ")."), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object u(CS cs) {
        C7468t10 c7468t10;
        int i;
        String f;
        UG ug;
        int i2;
        String str;
        C0573Fm2 c0573Fm2;
        if (cs instanceof C7468t10) {
            c7468t10 = (C7468t10) cs;
            int i3 = c7468t10.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7468t10.X = i3 - Integer.MIN_VALUE;
                Object obj = c7468t10.V;
                Serializable serializable = EnumC7579tT.N;
                i = c7468t10.X;
                if (i != 0) {
                    LX2.c(obj);
                    C6719q10 D = C6719q10.c.D(this.b);
                    if (!D.a()) {
                        return AbstractC8195vw.s("success", "message", "Driving mode abhi OFF hai — calls normal aa rahe hain.", true);
                    }
                    long j = D.b.getLong("since", 0L);
                    f = j > 0 ? AbstractC1815Rl1.f(BU2.f((System.currentTimeMillis() - j) / 60000, 0L), " (", " minute se)") : "";
                    C0573Fm2 c0573Fm22 = C0573Fm2.a;
                    ug = UG.U;
                    String d2 = D.d();
                    c7468t10.Q = c0573Fm22;
                    c7468t10.R = f;
                    c7468t10.S = ug;
                    c7468t10.T = d2;
                    c7468t10.U = 1;
                    c7468t10.X = 1;
                    Serializable p = p(c7468t10);
                    if (p == serializable) {
                        return serializable;
                    }
                    i2 = 1;
                    str = d2;
                    obj = p;
                    c0573Fm2 = c0573Fm22;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c7468t10.U;
                    str = c7468t10.T;
                    ug = c7468t10.S;
                    f = c7468t10.R;
                    c0573Fm2 = c7468t10.Q;
                    LX2.c(obj);
                }
                boolean z = i2 != 0;
                ug.getClass();
                return C0573Fm2.c(c0573Fm2, z, AT0.i("Driving mode ON hai", f, ". Har call kat raha hai aur caller ko ye SMS ja raha hai: \"", UG.Y(str, (String) obj), "\""));
            }
        }
        c7468t10 = new C7468t10(this, cs);
        Object obj2 = c7468t10.V;
        Serializable serializable2 = EnumC7579tT.N;
        i = c7468t10.X;
        if (i != 0) {
        }
        if (i2 != 0) {
        }
        ug.getClass();
        return C0573Fm2.c(c0573Fm2, z, AT0.i("Driving mode ON hai", f, ". Har call kat raha hai aur caller ko ye SMS ja raha hai: \"", UG.Y(str, (String) obj2), "\""));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object v(CS cs) {
        O42 o42;
        int i;
        P42 p42;
        C7482t42 c7482t42;
        P42 p422;
        Integer num;
        A42 a42;
        C8728y32 c8728y32;
        boolean z;
        P42 p423;
        Object c;
        A42 a422;
        if (cs instanceof O42) {
            o42 = (O42) cs;
            int i2 = o42.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o42.V = i2 - Integer.MIN_VALUE;
                Object obj = o42.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = o42.V;
                J42 j42 = d;
                if (i != 0) {
                    LX2.c(obj);
                    C3479d42 c3479d42 = C3479d42.a;
                    C7482t42 c7482t422 = (C7482t42) C3479d42.f.getValue();
                    if (c7482t422 != null && (c7482t422.b() || c7482t422.k != null)) {
                        o42.Q = this;
                        o42.R = c7482t422;
                        o42.V = 1;
                        Object c2 = j42.c(o42, this.b, "play_room");
                        if (c2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7482t42 = c7482t422;
                        obj = c2;
                        p422 = this;
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        C3479d42 c3479d422 = C3479d42.a;
                        ArrayList j = C3479d42.j(c7482t42);
                        StringBuilder sb = new StringBuilder("Dost ke saath saanp-seedhi. ");
                        List list = S42.a;
                        A42 a423 = c7482t42.f;
                        sb.append(S42.l(a423, j));
                        sb.append(' ');
                        num = a423.e;
                        if (num == null) {
                        }
                        p422.getClass();
                        sb.append(g(booleanValue));
                        sb.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                        return AbstractC8195vw.s("success", "message", sb.toString(), true);
                    }
                    N32 n32 = N32.a;
                    o42.Q = this;
                    o42.V = 2;
                    obj = n32.m(o42);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    p42 = this;
                    C8728y32 c8728y322 = (C8728y32) obj;
                    a42 = c8728y322.c;
                    if (a42 == null) {
                    }
                } else {
                    if (i == 1) {
                        c7482t42 = (C7482t42) o42.R;
                        p422 = o42.Q;
                        LX2.c(obj);
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        C3479d42 c3479d4222 = C3479d42.a;
                        ArrayList j2 = C3479d42.j(c7482t42);
                        StringBuilder sb2 = new StringBuilder("Dost ke saath saanp-seedhi. ");
                        List list2 = S42.a;
                        A42 a4232 = c7482t42.f;
                        sb2.append(S42.l(a4232, j2));
                        sb2.append(' ');
                        num = a4232.e;
                        if (num == null) {
                            sb2.append(S42.c(num.intValue(), j2));
                            sb2.append(' ');
                        } else {
                            sb2.append(c7482t42.i ? "Ab Boss ki baari." : AbstractC1815Rl1.g("Ab ", S42.m(a4232.c, j2), " ki baari."));
                            sb2.append(' ');
                        }
                        p422.getClass();
                        sb2.append(g(booleanValue2));
                        sb2.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                        return AbstractC8195vw.s("success", "message", sb2.toString(), true);
                    }
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a422 = o42.S;
                        c8728y32 = (C8728y32) o42.R;
                        p423 = o42.Q;
                        LX2.c(obj);
                        z = ((Boolean) obj).booleanValue();
                        a42 = a422;
                        B42 b42 = c8728y32.h;
                        String m = AbstractC5894mj.m(AbstractC1815Rl1.h("Boss ka record tumhare khilaf: ", b42.a, " games, "), b42.b, " jeete.");
                        if (a42 == null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi koi saanp-seedhi nahi chal rahi. ", m, " Shuru karni ho to snakes_start."), true);
                        }
                        N32 n322 = N32.a;
                        ArrayList l = N32.l(a42.a);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(S42.l(a42, l));
                        sb3.append(' ');
                        if (a42.b()) {
                            sb3.append(S42.c(a42.e.intValue(), l));
                            sb3.append(" Nayi game ke liye snakes_start. ");
                        } else {
                            p423.getClass();
                            sb3.append(y(a42));
                            sb3.append(' ');
                        }
                        sb3.append(m);
                        sb3.append(' ');
                        p423.getClass();
                        sb3.append(g(z));
                        sb3.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                        return AbstractC8195vw.s("success", "message", sb3.toString(), true);
                    }
                    p42 = o42.Q;
                    LX2.c(obj);
                    C8728y32 c8728y3222 = (C8728y32) obj;
                    a42 = c8728y3222.c;
                    if (a42 == null) {
                        Context context = p42.b;
                        o42.Q = p42;
                        o42.R = c8728y3222;
                        o42.S = a42;
                        o42.V = 3;
                        c = d.c(o42, context, "snakes");
                        if (c == enumC7579tT) {
                            return enumC7579tT;
                        }
                        a422 = a42;
                        P42 p424 = p42;
                        c8728y32 = c8728y3222;
                        obj = c;
                        p423 = p424;
                        z = ((Boolean) obj).booleanValue();
                        a42 = a422;
                        B42 b422 = c8728y32.h;
                        String m2 = AbstractC5894mj.m(AbstractC1815Rl1.h("Boss ka record tumhare khilaf: ", b422.a, " games, "), b422.b, " jeete.");
                        if (a42 == null) {
                        }
                    } else {
                        P42 p425 = p42;
                        c8728y32 = c8728y3222;
                        z = false;
                        p423 = p425;
                        B42 b4222 = c8728y32.h;
                        String m22 = AbstractC5894mj.m(AbstractC1815Rl1.h("Boss ka record tumhare khilaf: ", b4222.a, " games, "), b4222.b, " jeete.");
                        if (a42 == null) {
                        }
                    }
                }
            }
        }
        o42 = new O42(this, cs);
        Object obj2 = o42.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = o42.V;
        J42 j422 = d;
        if (i != 0) {
        }
    }

    public boolean w(int i, String str, int i2) {
        Object rk1;
        Context context = this.b;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (!C4536hI0.w.r(context).s()) {
            return false;
        }
        if (!AbstractC8960yz2.a(i, str, SK.d0(C8266wD0.b(3, 0L), Collections.singletonList(C8266wD0.c(3, 0L))))) {
            return false;
        }
        C9061zO1 w = C9061zO1.e.w(context);
        long n = n(i, i2) + 20000;
        EnumC8561xO1 enumC8561xO1 = EnumC8561xO1.Q;
        List<C8811yO1> a = w.a();
        if (!a.isEmpty()) {
            for (C8811yO1 c8811yO1 : a) {
                if (c8811yO1.b == enumC8561xO1 && c8811yO1.d == n) {
                    return true;
                }
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        C8811yO1 b = w.b(new C7495t8(n, currentTimeMillis, str));
        if (b == null) {
            return false;
        }
        AbstractC6293oJ2.b(context, b, n);
        File file = W5.a;
        W5.c("TASK wake-up stored id=" + b.a + " in_s=" + ((n - currentTimeMillis) / 1000));
        rk1 = Boolean.TRUE;
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object x(AudioManager audioManager, CS cs) {
        C1953Su c1953Su;
        Object obj;
        int i;
        P42 p42;
        Object rk1;
        List list;
        Object obj2;
        if (cs instanceof C1953Su) {
            c1953Su = (C1953Su) cs;
            int i2 = c1953Su.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1953Su.U = i2 - Integer.MIN_VALUE;
                obj = c1953Su.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1953Su.U;
                if (i != 0) {
                    LX2.c(obj);
                    C0398Dv c0398Dv = C0398Dv.a;
                    C0398Dv.d(this.b);
                    if (Build.VERSION.SDK_INT < 31) {
                        try {
                            audioManager.setSpeakerphoneOn(false);
                        } catch (Throwable unused) {
                        }
                    }
                    c1953Su.Q = this;
                    c1953Su.R = audioManager;
                    c1953Su.U = 1;
                    obj = e(audioManager, false, 500L, c1953Su);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    p42 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    audioManager = c1953Su.R;
                    p42 = c1953Su.Q;
                    LX2.c(obj);
                }
                AudioManager audioManager2 = audioManager;
                if (!((Boolean) obj).booleanValue()) {
                    return Boolean.TRUE;
                }
                try {
                    Object systemService = p42.b.getSystemService("telecom");
                    TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
                    rk1 = telecomManager != null ? telecomManager.getDefaultDialerPackage() : null;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                J31 j = C1310Mp0.j(new J8((String) rk1, 3));
                if (j != null && (list = j.b) != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        List list2 = N72.a;
                        if (N72.a(((I31) obj2).a, new K72((Set) null, (Set) null, 7)) == L72.O) {
                            break;
                        }
                    }
                    I31 i31 = (I31) obj2;
                    if (i31 != null) {
                        PendingIntent pendingIntent = i31.b;
                        if (pendingIntent != null) {
                            try {
                                pendingIntent.send();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (pendingIntent != null) {
                            c1953Su.Q = null;
                            c1953Su.R = null;
                            c1953Su.U = 2;
                            obj = p42.e(audioManager2, false, 1500L, c1953Su);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        return Boolean.FALSE;
                    }
                }
                return Boolean.FALSE;
            }
        }
        c1953Su = new C1953Su(this, cs);
        obj = c1953Su.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1953Su.U;
        if (i != 0) {
        }
        AudioManager audioManager22 = audioManager;
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ac  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z(CS cs) {
        RL0 rl0;
        int i;
        EnumC2668Zq2 l;
        P42 p42;
        boolean z;
        int i2;
        int i3;
        int ordinal;
        String str;
        String str2;
        Object h;
        int i4;
        P42 p422;
        String str3;
        String i5;
        if (cs instanceof RL0) {
            rl0 = (RL0) cs;
            int i6 = rl0.X;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                rl0.X = i6 - Integer.MIN_VALUE;
                Object obj = rl0.V;
                Object obj2 = EnumC7579tT.N;
                i = rl0.X;
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                if (i != 0) {
                    LX2.c(obj);
                    Context context = this.b;
                    if (WZ2.a(context)) {
                        return AbstractC8195vw.s("success", "message", "Phone pehle se khula hai.", true);
                    }
                    boolean e = WZ2.e(context);
                    C5435kt0 c5435kt0 = UnlockActivity.O;
                    l = C5435kt0.l(context);
                    ?? r15 = (l == null || !l.a()) ? 0 : 1;
                    if (l == EnumC2668Zq2.GUARDIAN_OFF) {
                        W5.c("UNLOCK guardian off - saved credential for any voice (owner's rule 2026-10-26)");
                    }
                    C7450sx0 c7450sx0 = new C7450sx0(this, 6);
                    rl0.Q = this;
                    rl0.R = l;
                    rl0.S = e;
                    rl0.T = r15;
                    rl0.X = 1;
                    obj = c5435kt0.u(context, r15, c7450sx0, rl0);
                    if (obj == obj2) {
                        return obj2;
                    }
                    p42 = this;
                    z = e;
                    i2 = r15;
                } else if (i == 1) {
                    i2 = rl0.T;
                    boolean z2 = rl0.S;
                    EnumC2668Zq2 enumC2668Zq2 = rl0.R;
                    p42 = rl0.Q;
                    LX2.c(obj);
                    z = z2;
                    l = enumC2668Zq2;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = rl0.U;
                    i2 = rl0.T;
                    z = rl0.S;
                    l = rl0.R;
                    p422 = rl0.Q;
                    LX2.c(obj);
                    str2 = null;
                    i5 = KQ2.i(l, i4 == 0, i4 == 0 && l.b() && C0900Iq1.c(p422.b));
                    if (i5 == null) {
                        if (i4 != 0) {
                            return AbstractC8195vw.s("success", "message", "Phone khul gaya. ".concat(i5), true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", i5, false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s;
                        }
                        s.put("_reason", "needs_input");
                        return s;
                    }
                    p42 = p422;
                    i3 = i4;
                    if (i3 == 0) {
                        return AbstractC8195vw.s("success", "message", "Phone khul gaya.", true);
                    }
                    if (!z) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Screen on nahi ho payi. Ek baar phone jaga do.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s2;
                        }
                        s2.put("_reason", "needs_input");
                        return s2;
                    }
                    if (i2 != 0) {
                        Context context2 = p42.b;
                        if (!c0900Iq1.a(context2)) {
                            str3 = "Is phone pe pattern surakshit tarike se save nahi ho pa raha, isliye ye feature band hai. Bina encryption ke rakhna theek nahi.";
                        } else if (c0900Iq1.j(context2)) {
                            str3 = AbstractC1815Rl1.f(c0900Iq1.l(context2), "Lagataar 3 baar galat gaya, to maine khud try karna thodi der ke liye rok diya hai — ", " minute me apne aap chalu ho jayega, feature band nahi hua. Ya to phone ka lock badal gaya hai, ya jagah sahi nahi hai.");
                        }
                        if (str3 == null) {
                            str3 = i2 != 0 ? "Try kiya par phone nahi khula. Ek baar khud unlock kar do." : "Unlock nahi hua — fingerprint/PIN wali screen aayi thi par confirm nahi hua. Phone unlock karke phir bolo.";
                        }
                        JSONObject s3 = AbstractC8195vw.s("success", "message", str3, false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            return s3;
                        }
                        s3.put("_reason", "needs_input");
                        return s3;
                    }
                    str3 = str2;
                    if (str3 == null) {
                    }
                    JSONObject s32 = AbstractC8195vw.s("success", "message", str3, false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                }
                EnumC4427gr2 enumC4427gr2 = (EnumC4427gr2) obj;
                i3 = enumC4427gr2 != EnumC4427gr2.UNLOCKED ? 1 : 0;
                ordinal = enumC4427gr2.ordinal();
                if (ordinal != 0 || ordinal == 1) {
                    str = null;
                } else if (ordinal == 2) {
                    str = "Theek hai, phone unlock nahi kiya. Jab kholna ho to bolna.";
                } else if (ordinal == 3) {
                    str = "Screen band ho gayi, isliye unlock ka intezaar chhod diya. Phone khol ke phir bolo.";
                } else {
                    if (ordinal != 4) {
                        throw new RuntimeException();
                    }
                    str = "Unlock wali screen nahi khul payi. Phone khud unlock karke phir bolo.";
                }
                if (str == null) {
                    String str4 = enumC4427gr2 == EnumC4427gr2.NOT_SHOWN ? "blocked_by_os" : "needs_input";
                    JSONObject s4 = AbstractC8195vw.s("success", "message", str, false);
                    if (!AbstractC2396Xa2.p(str4)) {
                        s4.put("_reason", str4);
                    }
                    return s4;
                }
                if (l == null || i2 != 0) {
                    str2 = null;
                    if (i3 == 0) {
                    }
                } else {
                    Context context3 = p42.b;
                    rl0.Q = p42;
                    rl0.R = l;
                    rl0.S = z;
                    rl0.T = i2;
                    rl0.U = i3;
                    rl0.X = 2;
                    if (l.b()) {
                        str2 = null;
                        h = KX2.h(AbstractC7349sY.b, new N40(context3.getApplicationContext(), l, null), rl0);
                    } else {
                        h = Boolean.FALSE;
                        str2 = null;
                    }
                    if (h == obj2) {
                        return obj2;
                    }
                    i4 = i3;
                    p422 = p42;
                    if (i4 == 0) {
                    }
                    i5 = KQ2.i(l, i4 == 0, i4 == 0 && l.b() && C0900Iq1.c(p422.b));
                    if (i5 == null) {
                    }
                }
            }
        }
        rl0 = new RL0(this, cs);
        Object obj3 = rl0.V;
        Object obj22 = EnumC7579tT.N;
        i = rl0.X;
        C0900Iq1 c0900Iq12 = C0900Iq1.a;
        if (i != 0) {
        }
        EnumC4427gr2 enumC4427gr22 = (EnumC4427gr2) obj3;
        if (enumC4427gr22 != EnumC4427gr2.UNLOCKED) {
        }
        ordinal = enumC4427gr22.ordinal();
        if (ordinal != 0) {
        }
        str = null;
        if (str == null) {
        }
    }
}
