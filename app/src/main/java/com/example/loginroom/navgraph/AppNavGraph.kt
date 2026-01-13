import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.loginroom.view.HomeScreen
import com.example.loginroom.view.LoginScreen
import com.example.loginroom.view.LoginViewModel

@Composable
fun AppNavGraph(
    vm: LoginViewModel,
    navController: NavHostController
){
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable ("login") {
            LoginScreen(
                navController = navController,
                vm = vm
            )
        }

        composable ("home") {
            HomeScreen(
                  vm = vm
            )
        }
    }
}