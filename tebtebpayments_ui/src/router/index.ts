import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Listings from '../components/Listings.vue';
import ListingDetail from '../components/ListingDetail.vue';
import Categorys from '../components/Categorys.vue';
import CategoryDetail from '../components/CategoryDetail.vue';
import Bids from '../components/Bids.vue';
import BidDetail from '../components/BidDetail.vue';
import Orders from '../components/Orders.vue';
import OrderDetail from '../components/OrderDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Feedbacks from '../components/Feedbacks.vue';
import FeedbackDetail from '../components/FeedbackDetail.vue';
import ShippingAddresss from '../components/ShippingAddresss.vue';
import ShippingAddressDetail from '../components/ShippingAddressDetail.vue';
import Invoices from '../components/Invoices.vue';
import InvoiceDetail from '../components/InvoiceDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import WishLists from '../components/WishLists.vue';
import WishListDetail from '../components/WishListDetail.vue';
import Promotions from '../components/Promotions.vue';
import PromotionDetail from '../components/PromotionDetail.vue';
import SupportTickets from '../components/SupportTickets.vue';
import SupportTicketDetail from '../components/SupportTicketDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Carts from '../components/Carts.vue';
import CartDetail from '../components/CartDetail.vue';
import CartItems from '../components/CartItems.vue';
import CartItemDetail from '../components/CartItemDetail.vue';
import Notifications from '../components/Notifications.vue';
import NotificationDetail from '../components/NotificationDetail.vue';
import Subscriptions from '../components/Subscriptions.vue';
import SubscriptionDetail from '../components/SubscriptionDetail.vue';
import Administrators from '../components/Administrators.vue';
import AdministratorDetail from '../components/AdministratorDetail.vue';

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
    path: '/listings',
    name: 'Listings',
    component: Listings
  },
  {
    path: '/listing/:id',
    name: 'ListingDetail',
    component: ListingDetail,
    props: true
  },
  {
    path: '/categorys',
    name: 'Categorys',
    component: Categorys
  },
  {
    path: '/category/:id',
    name: 'CategoryDetail',
    component: CategoryDetail,
    props: true
  },
  {
    path: '/bids',
    name: 'Bids',
    component: Bids
  },
  {
    path: '/bid/:id',
    name: 'BidDetail',
    component: BidDetail,
    props: true
  },
  {
    path: '/orders',
    name: 'Orders',
    component: Orders
  },
  {
    path: '/order/:id',
    name: 'OrderDetail',
    component: OrderDetail,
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
    path: '/feedbacks',
    name: 'Feedbacks',
    component: Feedbacks
  },
  {
    path: '/feedback/:id',
    name: 'FeedbackDetail',
    component: FeedbackDetail,
    props: true
  },
  {
    path: '/shippingAddresss',
    name: 'ShippingAddresss',
    component: ShippingAddresss
  },
  {
    path: '/shippingAddress/:id',
    name: 'ShippingAddressDetail',
    component: ShippingAddressDetail,
    props: true
  },
  {
    path: '/invoices',
    name: 'Invoices',
    component: Invoices
  },
  {
    path: '/invoice/:id',
    name: 'InvoiceDetail',
    component: InvoiceDetail,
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
    path: '/carts',
    name: 'Carts',
    component: Carts
  },
  {
    path: '/cart/:id',
    name: 'CartDetail',
    component: CartDetail,
    props: true
  },
  {
    path: '/cartItems',
    name: 'CartItems',
    component: CartItems
  },
  {
    path: '/cartItem/:id',
    name: 'CartItemDetail',
    component: CartItemDetail,
    props: true
  },
  {
    path: '/notifications',
    name: 'Notifications',
    component: Notifications
  },
  {
    path: '/notification/:id',
    name: 'NotificationDetail',
    component: NotificationDetail,
    props: true
  },
  {
    path: '/subscriptions',
    name: 'Subscriptions',
    component: Subscriptions
  },
  {
    path: '/subscription/:id',
    name: 'SubscriptionDetail',
    component: SubscriptionDetail,
    props: true
  },
  {
    path: '/administrators',
    name: 'Administrators',
    component: Administrators
  },
  {
    path: '/administrator/:id',
    name: 'AdministratorDetail',
    component: AdministratorDetail,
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
  history: createWebHashHistory(import.meta.env.BASE_URL),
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
