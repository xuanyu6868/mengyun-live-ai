package io.dcloud.sdk.core.p039v3.p042fd;

import android.app.Activity;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import io.dcloud.WebAppActivity;
import io.dcloud.base.C1271R;
import io.dcloud.sdk.activity.WebViewActivity;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.p042fd.DCCustomFeedAOL;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCCustomFeedAOL {

    /* renamed from: a */
    private final DCFeedAOL f2871a;

    /* renamed from: b */
    private final Activity f2872b;

    /* renamed from: c */
    private CountDownTimer f2873c;

    /* renamed from: g */
    private Runnable f2877g;

    /* renamed from: i */
    private TextView f2879i;

    /* renamed from: j */
    private FrameLayout f2880j;

    /* renamed from: d */
    private long f2874d = WebAppActivity.SPLASH_SECOND;

    /* renamed from: e */
    private boolean f2875e = false;

    /* renamed from: h */
    private boolean f2878h = false;

    /* renamed from: f */
    private final Handler f2876f = new Handler();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL$8 */
    class CountDownTimerC19948 extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ TextView f2896a;

        /* renamed from: b */
        final /* synthetic */ FrameLayout f2897b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC19948(long j, long j2, TextView textView, FrameLayout frameLayout) {
            super(j, j2);
            this.f2896a = textView;
            this.f2897b = frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m3235a(TextView textView, int i) {
            if (textView != null) {
                textView.setText(i + "s");
            }
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            DCCustomFeedAOL.this.f2875e = false;
            DCCustomFeedAOL.this.f2874d = 0L;
            if (DCCustomFeedAOL.this.f2878h) {
                return;
            }
            DCCustomFeedAOL.this.m3226c(this.f2896a, this.f2897b);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DCCustomFeedAOL.this.f2874d = j;
            final int iMax = Math.max(0, Math.round(j / 1000.0f));
            Activity activity = DCCustomFeedAOL.this.f2872b;
            final TextView textView = this.f2896a;
            activity.runOnUiThread(new Runnable() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL$8$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DCCustomFeedAOL.CountDownTimerC19948.m3235a(textView, iMax);
                }
            });
        }
    }

    public DCCustomFeedAOL(DCFeedAOL dCFeedAOL, Activity activity) {
        this.f2871a = dCFeedAOL;
        this.f2872b = activity;
    }

    public View getFeedAOLView() {
        DCFeedAOL dCFeedAOL = this.f2871a;
        if (dCFeedAOL != null) {
            if (dCFeedAOL.isExpressAd()) {
                return this.f2871a.getFeedAOLView(this.f2872b);
            }
            final FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f2872b).inflate(C1271R.layout.dcloud_ad_custom_feed_ad, (ViewGroup) null);
            if (this.f2871a.getMaterialType() == 1) {
                long videoDuration = (long) (this.f2871a.getVideoDuration() * 1000.0d);
                this.f2874d = videoDuration;
                ViewGroup viewGroup = (ViewGroup) frameLayout.findViewById(C1271R.id.videoContainer);
                View videoView = this.f2871a.getVideoView(this.f2872b);
                if (videoView != null) {
                    viewGroup.addView(videoView, new ViewGroup.LayoutParams(-1, -1));
                    TextView textView = (TextView) frameLayout.findViewById(C1271R.id.privacyInfo);
                    if (this.f2871a.getInteractionType() == 1) {
                        final AOLLoader.AppInfo appInfo = this.f2871a.getAppInfo();
                        SpannableString spannableString = new SpannableString(String.format(Locale.ENGLISH, "应用名称：%s|开发者：%s|应用版本：%s|隐私协议|权限详情|简介", appInfo.getAppName(), appInfo.getDeveloperName(), appInfo.getAppVersion()));
                        ClickableSpan clickableSpan = new ClickableSpan() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL.1
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View view) {
                                Intent intent = new Intent(DCCustomFeedAOL.this.f2872b, (Class<?>) WebViewActivity.class);
                                intent.putExtra("url", appInfo.getPrivacyUrl());
                                DCCustomFeedAOL.this.f2872b.startActivity(intent);
                            }
                        };
                        ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL.2
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View view) {
                                Intent intent = new Intent(DCCustomFeedAOL.this.f2872b, (Class<?>) WebViewActivity.class);
                                intent.putExtra("url", appInfo.getPermissionInfoUrl());
                                DCCustomFeedAOL.this.f2872b.startActivity(intent);
                            }
                        };
                        ClickableSpan clickableSpan3 = new ClickableSpan() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL.3
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View view) {
                                Intent intent = new Intent(DCCustomFeedAOL.this.f2872b, (Class<?>) WebViewActivity.class);
                                intent.putExtra("url", appInfo.getFunctionDescUrl());
                                DCCustomFeedAOL.this.f2872b.startActivity(intent);
                            }
                        };
                        spannableString.setSpan(clickableSpan, spannableString.toString().indexOf("隐私协议"), spannableString.toString().indexOf("隐私协议") + 4, 33);
                        spannableString.setSpan(clickableSpan2, spannableString.toString().indexOf("权限详情"), spannableString.toString().indexOf("权限详情") + 4, 33);
                        spannableString.setSpan(clickableSpan3, spannableString.toString().indexOf("简介"), spannableString.toString().indexOf("简介") + 2, 33);
                        textView.setText(spannableString);
                        textView.setVisibility(0);
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                    } else {
                        textView.setVisibility(8);
                    }
                    final TextView textView2 = (TextView) frameLayout.findViewById(C1271R.id.skipView);
                    textView2.setText(Math.max(0, Math.round(videoDuration / 1000.0f)) + "s");
                    this.f2879i = textView2;
                    this.f2880j = frameLayout;
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (DCCustomFeedAOL.this.f2875e) {
                                return;
                            }
                            if (DCCustomFeedAOL.this.f2877g != null) {
                                DCCustomFeedAOL.this.f2876f.removeCallbacks(DCCustomFeedAOL.this.f2877g);
                                DCCustomFeedAOL.this.f2878h = false;
                            }
                            if (frameLayout.getParent() instanceof ViewGroup) {
                                ((ViewGroup) frameLayout.getParent()).removeView(frameLayout);
                            }
                            DCCustomFeedAOL.this.f2871a.onClosed("");
                        }
                    });
                    this.f2871a.setVideoAdListener(new AOLLoader.VideoAdListener() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL.5
                        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
                        public void onProgressUpdate(long j, long j2) {
                        }

                        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
                        public void onVideoAdComplete() {
                            if (DCCustomFeedAOL.this.f2873c != null) {
                                DCCustomFeedAOL.this.f2873c.cancel();
                                DCCustomFeedAOL.this.f2873c = null;
                            }
                            DCCustomFeedAOL.this.f2875e = false;
                            DCCustomFeedAOL.this.f2874d = 0L;
                            if (DCCustomFeedAOL.this.f2878h) {
                                return;
                            }
                            DCCustomFeedAOL.this.m3226c(textView2, frameLayout);
                        }

                        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
                        public void onVideoAdPaused() {
                            DCCustomFeedAOL.this.m3216a();
                        }

                        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
                        public void onVideoAdResume() {
                            DCCustomFeedAOL.this.m3220b();
                        }

                        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
                        public void onVideoAdStartPlay() {
                            DCCustomFeedAOL.this.m3225c();
                        }

                        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
                        public void onVideoError(int i, String str) {
                            if (DCCustomFeedAOL.this.f2873c != null) {
                                DCCustomFeedAOL.this.f2873c.cancel();
                                DCCustomFeedAOL.this.f2873c = null;
                            }
                            DCCustomFeedAOL.this.f2875e = false;
                            DCCustomFeedAOL.this.m3226c(textView2, frameLayout);
                        }

                        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
                        public void onVideoLoad() {
                            DCCustomFeedAOL.this.m3221b(textView2, frameLayout);
                        }
                    });
                    this.f2871a.registerViewForInteraction(this.f2872b, frameLayout, new ArrayList<View>(videoView) { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL.6

                        /* renamed from: a */
                        final /* synthetic */ View f2892a;

                        {
                            this.f2892a = videoView;
                            add(videoView);
                        }
                    }, null, null);
                    return frameLayout;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3226c(final TextView textView, final FrameLayout frameLayout) {
        if (this.f2878h) {
            return;
        }
        CountDownTimer countDownTimer = this.f2873c;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f2873c = null;
        }
        this.f2875e = false;
        this.f2874d = 0L;
        this.f2872b.runOnUiThread(new Runnable() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m3217a(textView, frameLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3221b(TextView textView, FrameLayout frameLayout) {
        CountDownTimer countDownTimer = this.f2873c;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f2873c = null;
        }
        if (this.f2874d <= 0) {
            this.f2874d = 1000L;
        }
        this.f2873c = new CountDownTimerC19948(this.f2874d, 1000L, textView, frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m3217a(TextView textView, final FrameLayout frameLayout) {
        if (textView != null) {
            textView.setText("关闭");
        }
        Runnable runnable = this.f2877g;
        if (runnable != null) {
            this.f2876f.removeCallbacks(runnable);
        }
        this.f2877g = new Runnable() { // from class: io.dcloud.sdk.core.v3.fd.DCCustomFeedAOL.7
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout frameLayout2 = frameLayout;
                if (frameLayout2 != null && (frameLayout2.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) frameLayout.getParent()).removeView(frameLayout);
                }
                DCCustomFeedAOL.this.f2878h = false;
                DCCustomFeedAOL.this.f2871a.onClosed("");
            }
        };
        this.f2878h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3220b() {
        TextView textView;
        FrameLayout frameLayout;
        if (this.f2875e || this.f2874d <= 0 || (textView = this.f2879i) == null || (frameLayout = this.f2880j) == null) {
            return;
        }
        m3221b(textView, frameLayout);
        m3225c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3225c() {
        CountDownTimer countDownTimer = this.f2873c;
        if (countDownTimer == null || this.f2875e) {
            return;
        }
        this.f2875e = true;
        countDownTimer.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3216a() {
        CountDownTimer countDownTimer = this.f2873c;
        if (countDownTimer == null || !this.f2875e) {
            return;
        }
        countDownTimer.cancel();
        this.f2873c = null;
        this.f2875e = false;
    }
}
