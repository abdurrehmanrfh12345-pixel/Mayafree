package defpackage;

import android.app.assist.AssistContent;
import android.app.assist.AssistStructure;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.service.voice.VoiceInteractionSession;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;
import java.util.LinkedHashSet;

/* renamed from: d61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3486d61 extends VoiceInteractionSession {
    public final Handler N;
    public boolean O;
    public final RunnableC3235c61 P;

    public C3486d61(Context context) {
        super(context);
        this.N = new Handler(Looper.getMainLooper());
        this.P = new RunnableC3235c61(this, 0);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, SG1] */
    public static String a(AssistStructure assistStructure) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ?? obj = new Object();
        obj.N = 500;
        int windowNodeCount = assistStructure.getWindowNodeCount();
        for (int i = 0; i < windowNodeCount; i++) {
            AssistStructure.ViewNode rootViewNode = assistStructure.getWindowNodeAt(i).getRootViewNode();
            if (rootViewNode != null) {
                b(obj, linkedHashSet, rootViewNode);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        String R = SK.R(linkedHashSet, " | ", null, null, null, 62);
        return R.length() <= 1200 ? R : AbstractC1564Pa2.p0(1200, R).concat("…");
    }

    public static final void b(SG1 sg1, LinkedHashSet linkedHashSet, AssistStructure.ViewNode viewNode) {
        String obj;
        String obj2;
        String obj3;
        String obj4;
        int i = sg1.N;
        sg1.N = i - 1;
        if (i <= 0) {
            return;
        }
        if (viewNode.getVisibility() == 0) {
            CharSequence text = viewNode.getText();
            if (text != null && (obj3 = text.toString()) != null && (obj4 = AbstractC1564Pa2.s0(obj3).toString()) != null) {
                if (obj4.length() <= 0) {
                    obj4 = null;
                }
                if (obj4 != null) {
                    linkedHashSet.add(obj4);
                }
            }
            CharSequence contentDescription = viewNode.getContentDescription();
            if (contentDescription != null && (obj = contentDescription.toString()) != null && (obj2 = AbstractC1564Pa2.s0(obj).toString()) != null) {
                String str = obj2.length() > 0 ? obj2 : null;
                if (str != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        int childCount = viewNode.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            b(sg1, linkedHashSet, viewNode.getChildAt(i2));
        }
    }

    public final void c(String str) {
        if (this.O) {
            return;
        }
        this.O = true;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        Context context = getContext();
        C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ASSIST_WAKE").putExtra("extra_text", str));
        this.N.postDelayed(new RunnableC3235c61(this, 1), 1400L);
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onBackPressed() {
        hide();
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final View onCreateContentView() {
        TextView textView = new TextView(getContext());
        textView.setText("🎙️ MAYA sun rahi hai…");
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setPadding(48, 28, 48, 28);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(60.0f);
        gradientDrawable.setColor(Color.parseColor("#E6101828"));
        gradientDrawable.setStroke(2, Color.parseColor("#4053E8F5"));
        textView.setBackground(gradientDrawable);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setOnClickListener(new ViewOnClickListenerC3747e90(this, 1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams.bottomMargin = 180;
        frameLayout.addView(textView, layoutParams);
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    @Override // android.service.voice.VoiceInteractionSession
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onHandleAssist(Bundle bundle, AssistStructure assistStructure, AssistContent assistContent) {
        Object rk1;
        Object a;
        Object rk12;
        Uri webUri;
        Object uri;
        String str;
        String str2;
        this.N.removeCallbacks(this.P);
        if (assistStructure != null) {
            try {
                a = a(assistStructure);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
        } else {
            a = null;
        }
        rk1 = a;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str3 = (String) rk1;
        if (assistContent != null) {
            try {
                webUri = assistContent.getWebUri();
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (webUri != null) {
                uri = webUri.toString();
                rk12 = uri;
                if (rk12 instanceof RK1) {
                    rk12 = null;
                }
                str = (String) rk12;
                if (str != null) {
                    if (!(!AbstractC2396Xa2.p(str))) {
                        str = null;
                    }
                    if (str != null) {
                        str2 = "PAGE: ".concat(str);
                        String R = SK.R(AbstractC6140ni.v(new String[]{str2, str3}), "  ", null, null, null, 62);
                        c(AbstractC2396Xa2.p(R) ? null : R);
                    }
                }
                str2 = null;
                String R2 = SK.R(AbstractC6140ni.v(new String[]{str2, str3}), "  ", null, null, null, 62);
                c(AbstractC2396Xa2.p(R2) ? null : R2);
            }
        }
        uri = null;
        rk12 = uri;
        if (rk12 instanceof RK1) {
        }
        str = (String) rk12;
        if (str != null) {
        }
        str2 = null;
        String R22 = SK.R(AbstractC6140ni.v(new String[]{str2, str3}), "  ", null, null, null, 62);
        c(AbstractC2396Xa2.p(R22) ? null : R22);
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onHandleScreenshot(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        try {
            if (bitmap.getWidth() > 1280) {
                bitmap = Bitmap.createScaledBitmap(bitmap, 1280, (int) ((bitmap.getHeight() * 1280) / bitmap.getWidth()), true);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            MayaForegroundService.e7 = byteArrayOutputStream.toByteArray();
            MayaForegroundService.f7 = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onHide() {
        this.N.removeCallbacksAndMessages(null);
        super.onHide();
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onShow(Bundle bundle, int i) {
        super.onShow(bundle, i);
        this.O = false;
        this.N.postDelayed(this.P, 900L);
    }
}
