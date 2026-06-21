package ge.btu.recipemaster.ui.screens.about

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text("RecipeMaster", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            "RecipeMaster არის კულინარიული რეცეპტების აპლიკაცია, რომელიც საშუალებას გაძლევთ " +
                "მოძებნოთ მსოფლიოს სხვადასხვა კერძების რეცეპტები, დაათვალიეროთ ისინი კატეგორიების " +
                "მიხედვით, შეინახოთ საყვარელი რეცეპტები ლოკალურად და მოუსმინოთ მომზადების " +
                "ინსტრუქციას ხმოვანი სინთეზის (Text-to-Speech) საშუალებით.",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text("ტექნოლოგიები:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        listOf(
            "Kotlin + Jetpack Compose (UI, ერთიანად, findViewById გარეშე)",
            "MVVM არქიტექტურა (Model / Repository / ViewModel / View)",
            "Retrofit + TheMealDB REST API (დისტანციური ბაზა)",
            "Room ლოკალური ბაზა (ფავორიტი რეცეპტები, ოფლაინ წვდომა)",
            "Text-to-Speech ხმის სინთეზი — ახალი ფუნქციონალი",
            "Navigation Compose + გვერდითი მენიუ (Navigation Drawer)",
            "Coil — სურათების ჩატვირთვა ინტერნეტიდან"
        ).forEach {
            Text(
                "• $it",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 2.dp)
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            "ავტორი: BTU — ციფრული ტრანსფორმაციის კურსის ფინალური გამოცდის პროექტი.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
