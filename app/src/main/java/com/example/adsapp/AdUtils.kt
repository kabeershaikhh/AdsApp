import android.app.Activity
import android.util.Log
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.appopen.AppOpenAd

fun Activity.loadAppOpenAd(adUnitId: String, onAdClosed: () -> Unit) {
    val request = AdRequest.Builder().build()

    AppOpenAd.load(
        this,
        adUnitId,
        request,
        object : AppOpenAd.AppOpenAdLoadCallback() {
            override fun onAdLoaded(ad: AppOpenAd) {
                Log.d("Ads", "App Open Ad Loaded")

                ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        Log.d("Ads", "App Open Ad Closed")
                        onAdClosed()
                    }

                    override fun onAdFailedToShowFullScreenContent(p0: com.google.android.gms.ads.AdError) {
                        Log.e("Ads", "Failed to show App Open Ad: ${p0.message}")
                        onAdClosed()
                    }
                }

                ad.show(this@loadAppOpenAd)
            }

            override fun onAdFailedToLoad(error: com.google.android.gms.ads.LoadAdError) {
                Log.e("Ads", "Failed to load App Open Ad: ${error.message}")
                onAdClosed()
            }
        }
    )
}
