package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ED2 {
    public static final C5435kt0 Q;
    public static final List R;
    public static final List S;
    public static final List T;
    public static final ED2 U;
    public static final ED2 V;
    public static final ED2 W;
    public static final ED2 X;
    public static final ED2 Y;
    public static final /* synthetic */ ED2[] Z;
    public static final /* synthetic */ C2980b50 a0;
    public final String N;
    public final String O;
    public final String P;

    static {
        ED2 ed2 = new ED2("ABOUT_USER", 0, "about_user", "About him", "Identity, work, where he lives, his situation and circumstances. The durable facts about who this person is.");
        U = ed2;
        ED2 ed22 = new ED2("ROUTINE", 1, "routine", "Routine", "Time-of-day and day-of-week patterns — when he wakes, works, commutes, winds down. Only what was OBSERVED in the activity log, never what he said his routine is.");
        ED2 ed23 = new ED2("PEOPLE", 2, "people", "People", "Who matters to him, their relationship to him, and — importantly — how HE refers to them versus the contact name on the phone.");
        V = ed23;
        ED2 ed24 = new ED2("PREFERENCES", 3, "preferences", "Preferences", "Likes, dislikes, style, and how he wants to be spoken to. Length of answers, tone, what annoys him.");
        W = ed24;
        ED2 ed25 = new ED2("PROJECTS", 4, "projects", "Projects", "What he is working on and the current state of each. Drop a project once the evidence says it is finished or abandoned.");
        X = ed25;
        ED2 ed26 = new ED2("DEVICES", 5, "devices", "Devices", "His phone, home, IoT and hardware setup. What is connected to what, and what he calls each thing.");
        Y = ed26;
        ED2[] ed2Arr = {ed2, ed22, ed23, ed24, ed25, ed26, new ED2("LEARNED", 6, "learned", "What I've learned", "What YOU have learned about serving him well — from what actually worked and what did not. Not facts about him: lessons about how to help him. Each line should be something you would do differently.")};
        Z = ed2Arr;
        a0 = new C2980b50(ed2Arr);
        Q = new C5435kt0(18);
        R = TK.m("whatsapp", "call", "sms", "contact", "email", "telegram", "message", "favorite", "sos");
        S = TK.m("code", "coding", "research", "script", "document", "github", "gitlab", "notion", "linear", "todoist", "whiteboard", "web_project", "mission");
        T = TK.m("torch", "bluetooth", "wifi", "volume", "brightness", "smart", "home", "device", "airplane", "ringer", "screen", "alarm", "battery");
    }

    public ED2(String str, int i, String str2, String str3, String str4) {
        this.N = str2;
        this.O = str3;
        this.P = str4;
    }

    public static ED2 valueOf(String str) {
        return (ED2) Enum.valueOf(ED2.class, str);
    }

    public static ED2[] values() {
        return (ED2[]) Z.clone();
    }

    public final String a() {
        return AbstractC6454oy.g(new StringBuilder(), this.N, ".md");
    }

    public final boolean b(C3731e50 c3731e50) {
        String R2 = SK.R(c3731e50.f, " ", null, null, C4514hC2.Y, 30);
        int ordinal = ordinal();
        EnumC4233g50 enumC4233g50 = c3731e50.c;
        EnumC2447Xn1 enumC2447Xn1 = c3731e50.h;
        switch (ordinal) {
            case 0:
                if (enumC4233g50 != EnumC4233g50.N) {
                    return false;
                }
                break;
            case 1:
                break;
            case 2:
                List list = R;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return false;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC1564Pa2.x(R2, (String) it.next(), false)) {
                        break;
                    }
                }
                return false;
            case 3:
                if ((enumC2447Xn1 == null || (enumC2447Xn1 != EnumC2447Xn1.P && enumC2447Xn1 != EnumC2447Xn1.Q && enumC2447Xn1 != EnumC2447Xn1.R && enumC2447Xn1 != EnumC2447Xn1.T)) && enumC4233g50 != EnumC4233g50.Q) {
                    return false;
                }
                break;
            case 4:
                List list2 = S;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    return false;
                }
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC1564Pa2.x(R2, (String) it2.next(), false)) {
                        break;
                    }
                }
                return false;
            case 5:
                List list3 = T;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    return false;
                }
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (AbstractC1564Pa2.x(R2, (String) it3.next(), false)) {
                        break;
                    }
                }
                return false;
            case 6:
                if (enumC2447Xn1 == null) {
                    return false;
                }
                break;
            default:
                throw new RuntimeException();
        }
        return true;
    }
}
