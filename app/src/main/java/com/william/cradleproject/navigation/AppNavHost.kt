import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import com.william.cradleproject.navigation.ROUT_ABOUT
import com.william.cradleproject.navigation.ROUT_ADMINDASHBOARD
import com.william.cradleproject.navigation.ROUT_CLIENTDASHBOARD
import com.william.cradleproject.navigation.ROUT_CONTACT
import com.william.cradleproject.navigation.ROUT_CONTENTMANAGER
import com.william.cradleproject.navigation.ROUT_FEEDBACKSUMMARY
import com.william.cradleproject.navigation.ROUT_HOME
import com.william.cradleproject.navigation.ROUT_LOGIN
import com.william.cradleproject.navigation.ROUT_MAINTENANCEREPORTS
import com.william.cradleproject.navigation.ROUT_MANAGEBOOKINGS
import com.william.cradleproject.navigation.ROUT_MANAGEHOTELS
import com.william.cradleproject.navigation.ROUT_MANAGEREWARDS
import com.william.cradleproject.navigation.ROUT_REGISTER
import com.william.cradleproject.navigation.ROUT_ROOMS
import com.william.cradleproject.navigation.ROUT_SCHEDULEMAINTENANCE
import com.william.cradleproject.navigation.ROUT_SERVICEANALYTICS
import com.william.cradleproject.navigation.ROUT_SPLASH
import com.william.cradleproject.navigation.ROUT_STAFFDASHBOARD
import com.william.cradleproject.navigation.ROUT_VIEWADVANCEREQUESTS
import com.william.cradleproject.navigation.ROUT_VIEWCLIENTCOMPLAINTS
import com.william.cradleproject.ui.screens.RegisterScreen
import com.william.cradleproject.ui.screens.about.AboutScreen
import com.william.cradleproject.ui.screens.admin.AdminDashboardScreen
import com.william.cradleproject.ui.screens.admin.ContentManagerScreen
import com.william.cradleproject.ui.screens.admin.FeedbackSummaryScreen
import com.william.cradleproject.ui.screens.admin.MaintenanceReport
import com.william.cradleproject.ui.screens.admin.MaintenanceReportsScreen
import com.william.cradleproject.ui.screens.admin.ManageBookingsScreen
import com.william.cradleproject.ui.screens.admin.ManageHotelsScreen
import com.william.cradleproject.ui.screens.admin.ManageRewardsScreen
import com.william.cradleproject.ui.screens.admin.ScheduleMaintenanceScreen
import com.william.cradleproject.ui.screens.admin.ServiceAnalyticsScreen
import com.william.cradleproject.ui.screens.admin.ViewAdvanceRequestsScreen
import com.william.cradleproject.ui.screens.auth.LoginScreen
import com.william.cradleproject.ui.screens.client.ClientDashboardScreen
import com.william.cradleproject.ui.screens.client.RoomPreviewScreen
import com.william.cradleproject.ui.screens.contact.ContactScreen
import com.william.cradleproject.ui.screens.home.HomeScreen
import com.william.cradleproject.ui.screens.splash.SplashScreen
import com.william.cradleproject.ui.screens.staff.StaffDashboardScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH,
    userRole: UserRole
) {
    val context = LocalContext.current

    val appDatabase = UserDatabase.getDatabase(context)
    val authRepository = UserRepository(appDatabase.userDao())
    val authViewModel: AuthViewModel =
        viewModel(factory = AuthViewModel.provideFactory(authRepository))

    val currentUser by authViewModel.currentUser.collectAsState()

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUT_HOME) {
            HomeScreen(navController, userRole)
        }
        composable(ROUT_ABOUT) {
            AboutScreen(navController)
        }
        composable(ROUT_CONTACT) {
            ContactScreen(navController)
        }
        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUT_ADMINDASHBOARD) {
            AdminDashboardScreen(navController)
        }
        composable(ROUT_CLIENTDASHBOARD) {
            ClientDashboardScreen(navController)
        }
        composable(ROUT_STAFFDASHBOARD) {
            StaffDashboardScreen(navController)
        }

        composable(ROUT_FEEDBACKSUMMARY) {
            FeedbackSummaryScreen(navController)
        }

        composable(ROUT_MAINTENANCEREPORTS) {
            MaintenanceReportsScreen(navController)
        }

        composable(ROUT_MANAGEBOOKINGS) {
            ManageBookingsScreen(navController)
        }

        composable(ROUT_MANAGEHOTELS) {
            ManageHotelsScreen(navController)
        }

        composable(ROUT_MANAGEREWARDS) {
            ManageRewardsScreen(navController)
        }

        composable(ROUT_ROOMS) {
            RoomPreviewScreen(navController)
        }

        composable(ROUT_SCHEDULEMAINTENANCE) {
            ScheduleMaintenanceScreen(navController)
        }

        composable(ROUT_SERVICEANALYTICS) {
            ServiceAnalyticsScreen(navController)
        }

        composable(ROUT_VIEWADVANCEREQUESTS) {
            ViewAdvanceRequestsScreen(navController)
        }

        composable(ROUT_VIEWCLIENTCOMPLAINTS) {
            VieScreen(navController)
        }

        composable(ROUT_MAINTENANCEREPORTS) {
            MaintenanceReportsScreen(navController)
        }

        composable(ROUT_MAINTENANCEREPORTS) {
            MaintenanceReportsScreen(navController)
        }

        composable(ROUT_CONTENTMANAGER) {
            currentUser?.let {
                ContentManagerScreen(
                    navController = navController,
                    currentUser = it,
                    authViewModel = authViewModel
                )
            }
        }

        composable("qr_scanner") { QrCodeScannerScreen(navController) }

        composable("room_details/{roomTitle}") { backStackEntry ->
            val roomTitle = backStackEntry.arguments?.getString("roomTitle") ?: "Room"
            RoomDetailsScreen(
                navController = navController,
                roomTitle = roomTitle
            )
        }


        composable(ROUT_REGISTER) {
            RegisterScreen(authViewModel, navController) {
                navController.navigate(ROUT_LOGIN) {
                    popUpTo(ROUT_REGISTER) { inclusive = true }
                }
            }
        }
        composable(ROUT_LOGIN) {
            LoginScreen(authViewModel, navController)
            navController.navigate(ROUT_HOME) {
                popUpTo(ROUT_LOGIN) { inclusive = true }
            }
        }
    }
}
