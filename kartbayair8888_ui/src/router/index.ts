import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Propertys from '../components/Propertys.vue';
import PropertyDetail from '../components/PropertyDetail.vue';
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Reservations from '../components/Reservations.vue';
import ReservationDetail from '../components/ReservationDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import HostDetails from '../components/HostDetails.vue';
import HostDetailDetail from '../components/HostDetailDetail.vue';
import Locations from '../components/Locations.vue';
import LocationDetail from '../components/LocationDetail.vue';
import BookingHistorys from '../components/BookingHistorys.vue';
import BookingHistoryDetail from '../components/BookingHistoryDetail.vue';
import WishLists from '../components/WishLists.vue';
import WishListDetail from '../components/WishListDetail.vue';
import PropertyPhotos from '../components/PropertyPhotos.vue';
import PropertyPhotoDetail from '../components/PropertyPhotoDetail.vue';
import UserPreferences from '../components/UserPreferences.vue';
import UserPreferenceDetail from '../components/UserPreferenceDetail.vue';
import Promotions from '../components/Promotions.vue';
import PromotionDetail from '../components/PromotionDetail.vue';
import MessageThreads from '../components/MessageThreads.vue';
import MessageThreadDetail from '../components/MessageThreadDetail.vue';
import PropertyRules from '../components/PropertyRules.vue';
import PropertyRuleDetail from '../components/PropertyRuleDetail.vue';
import CleaningFees from '../components/CleaningFees.vue';
import CleaningFeeDetail from '../components/CleaningFeeDetail.vue';
import CalendarEvents from '../components/CalendarEvents.vue';
import CalendarEventDetail from '../components/CalendarEventDetail.vue';
import SupportTickets from '../components/SupportTickets.vue';
import SupportTicketDetail from '../components/SupportTicketDetail.vue';
import SearchHistorys from '../components/SearchHistorys.vue';
import SearchHistoryDetail from '../components/SearchHistoryDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/propertys',
    name: 'Propertys',
    component: Propertys
  },
  {
    path: '/property/:id',
    name: 'PropertyDetail',
    component: PropertyDetail,
    props: true
  },
  {
    path: '/users',
    name: 'Users',
    component: Users
  },
  {
    path: '/user/:id',
    name: 'UserDetail',
    component: UserDetail,
    props: true
  },
  {
    path: '/reservations',
    name: 'Reservations',
    component: Reservations
  },
  {
    path: '/reservation/:id',
    name: 'ReservationDetail',
    component: ReservationDetail,
    props: true
  },
  {
    path: '/reviews',
    name: 'Reviews',
    component: Reviews
  },
  {
    path: '/review/:id',
    name: 'ReviewDetail',
    component: ReviewDetail,
    props: true
  },
  {
    path: '/payments',
    name: 'Payments',
    component: Payments
  },
  {
    path: '/payment/:id',
    name: 'PaymentDetail',
    component: PaymentDetail,
    props: true
  },
  {
    path: '/amenitys',
    name: 'Amenitys',
    component: Amenitys
  },
  {
    path: '/amenity/:id',
    name: 'AmenityDetail',
    component: AmenityDetail,
    props: true
  },
  {
    path: '/messages',
    name: 'Messages',
    component: Messages
  },
  {
    path: '/message/:id',
    name: 'MessageDetail',
    component: MessageDetail,
    props: true
  },
  {
    path: '/hostDetails',
    name: 'HostDetails',
    component: HostDetails
  },
  {
    path: '/hostDetail/:id',
    name: 'HostDetailDetail',
    component: HostDetailDetail,
    props: true
  },
  {
    path: '/locations',
    name: 'Locations',
    component: Locations
  },
  {
    path: '/location/:id',
    name: 'LocationDetail',
    component: LocationDetail,
    props: true
  },
  {
    path: '/bookingHistorys',
    name: 'BookingHistorys',
    component: BookingHistorys
  },
  {
    path: '/bookingHistory/:id',
    name: 'BookingHistoryDetail',
    component: BookingHistoryDetail,
    props: true
  },
  {
    path: '/wishLists',
    name: 'WishLists',
    component: WishLists
  },
  {
    path: '/wishList/:id',
    name: 'WishListDetail',
    component: WishListDetail,
    props: true
  },
  {
    path: '/propertyPhotos',
    name: 'PropertyPhotos',
    component: PropertyPhotos
  },
  {
    path: '/propertyPhoto/:id',
    name: 'PropertyPhotoDetail',
    component: PropertyPhotoDetail,
    props: true
  },
  {
    path: '/userPreferences',
    name: 'UserPreferences',
    component: UserPreferences
  },
  {
    path: '/userPreference/:id',
    name: 'UserPreferenceDetail',
    component: UserPreferenceDetail,
    props: true
  },
  {
    path: '/promotions',
    name: 'Promotions',
    component: Promotions
  },
  {
    path: '/promotion/:id',
    name: 'PromotionDetail',
    component: PromotionDetail,
    props: true
  },
  {
    path: '/messageThreads',
    name: 'MessageThreads',
    component: MessageThreads
  },
  {
    path: '/messageThread/:id',
    name: 'MessageThreadDetail',
    component: MessageThreadDetail,
    props: true
  },
  {
    path: '/propertyRules',
    name: 'PropertyRules',
    component: PropertyRules
  },
  {
    path: '/propertyRule/:id',
    name: 'PropertyRuleDetail',
    component: PropertyRuleDetail,
    props: true
  },
  {
    path: '/cleaningFees',
    name: 'CleaningFees',
    component: CleaningFees
  },
  {
    path: '/cleaningFee/:id',
    name: 'CleaningFeeDetail',
    component: CleaningFeeDetail,
    props: true
  },
  {
    path: '/calendarEvents',
    name: 'CalendarEvents',
    component: CalendarEvents
  },
  {
    path: '/calendarEvent/:id',
    name: 'CalendarEventDetail',
    component: CalendarEventDetail,
    props: true
  },
  {
    path: '/supportTickets',
    name: 'SupportTickets',
    component: SupportTickets
  },
  {
    path: '/supportTicket/:id',
    name: 'SupportTicketDetail',
    component: SupportTicketDetail,
    props: true
  },
  {
    path: '/searchHistorys',
    name: 'SearchHistorys',
    component: SearchHistorys
  },
  {
    path: '/searchHistory/:id',
    name: 'SearchHistoryDetail',
    component: SearchHistoryDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
