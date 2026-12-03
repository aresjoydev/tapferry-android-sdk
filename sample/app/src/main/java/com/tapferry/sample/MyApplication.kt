package com.tapferry.sample

import android.app.Application
import android.util.Log
import com.tapferry.sdk.TapFerrySDK

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // 1. SDK 초기화
        TapFerrySDK.init(this, "YOUR_API_KEY")

        // 2. 딥링크 콜백 등록 (App Link로 앱이 열렸을 때)
        TapFerrySDK.onDeepLink { data ->
            Log.d("TapFerry", "딥링크 수신: ${data.path}")
            DeepLinkState.postResult(
                "딥링크 수신 (App Link)",
                "경로: ${data.path}\n파라미터: ${data.params}\nshortCode: ${data.shortCode ?: "없음"}\nlinkId: ${data.linkId ?: "없음"}"
            )
        }

        // 3. 디퍼드 딥링크 콜백 등록 (첫 실행 시 매칭 결과)
        TapFerrySDK.onDeferredDeepLink { data, error ->
            when {
                error != null -> {
                    Log.w("TapFerry", "디퍼드 매칭 실패: ${error.message}")
                    DeepLinkState.postResult(
                        "디퍼드 매칭 실패",
                        "오류: ${error.message}"
                    )
                }
                data != null -> {
                    Log.d("TapFerry", "디퍼드 딥링크 수신: ${data.path}")
                    DeepLinkState.postResult(
                        "디퍼드 딥링크 수신",
                        "경로: ${data.path}\n파라미터: ${data.params}\nshortCode: ${data.shortCode ?: "없음"}\nlinkId: ${data.linkId ?: "없음"}"
                    )
                }
            }
        }
    }
}
