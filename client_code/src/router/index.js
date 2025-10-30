import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import forumList from '@/views/pages/forum/list'
import chathelperList from '@/views/pages/chathelper/list'
import chathelperDetail from '@/views/pages/chathelper/formModel'
import chathelperAdd from '@/views/pages/chathelper/formAdd'
import aboutusList from '@/views/pages/aboutus/list'
import aboutusDetail from '@/views/pages/aboutus/formModel'
import aboutusAdd from '@/views/pages/aboutus/formAdd'
import systemintroList from '@/views/pages/systemintro/list'
import systemintroDetail from '@/views/pages/systemintro/formModel'
import systemintroAdd from '@/views/pages/systemintro/formAdd'
import syslogList from '@/views/pages/syslog/list'
import syslogDetail from '@/views/pages/syslog/formModel'
import syslogAdd from '@/views/pages/syslog/formAdd'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import chaodaiList from '@/views/pages/chaodai/list'
import chaodaiDetail from '@/views/pages/chaodai/formModel'
import chaodaiAdd from '@/views/pages/chaodai/formAdd'
import zhutiList from '@/views/pages/zhuti/list'
import zhutiDetail from '@/views/pages/zhuti/formModel'
import zhutiAdd from '@/views/pages/zhuti/formAdd'
import shicixinxiList from '@/views/pages/shicixinxi/list'
import shicixinxiDetail from '@/views/pages/shicixinxi/formModel'
import shicixinxiAdd from '@/views/pages/shicixinxi/formAdd'
import storeupList from '@/views/pages/storeup/list'
import xuexiziyuanList from '@/views/pages/xuexiziyuan/list'
import xuexiziyuanDetail from '@/views/pages/xuexiziyuan/formModel'
import xuexiziyuanAdd from '@/views/pages/xuexiziyuan/formAdd'
import xuexichengguoList from '@/views/pages/xuexichengguo/list'
import xuexichengguoDetail from '@/views/pages/xuexichengguo/formModel'
import xuexichengguoAdd from '@/views/pages/xuexichengguo/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'forumList',
			component: forumList
		}
		, {
			path: 'chathelperList',
			component: chathelperList
		}, {
			path: 'chathelperDetail',
			component: chathelperDetail
		}, {
			path: 'chathelperAdd',
			component: chathelperAdd
		}
		, {
			path: 'aboutusList',
			component: aboutusList
		}, {
			path: 'aboutusDetail',
			component: aboutusDetail
		}, {
			path: 'aboutusAdd',
			component: aboutusAdd
		}
		, {
			path: 'systemintroList',
			component: systemintroList
		}, {
			path: 'systemintroDetail',
			component: systemintroDetail
		}, {
			path: 'systemintroAdd',
			component: systemintroAdd
		}
		, {
			path: 'syslogList',
			component: syslogList
		}, {
			path: 'syslogDetail',
			component: syslogDetail
		}, {
			path: 'syslogAdd',
			component: syslogAdd
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'chaodaiList',
			component: chaodaiList
		}, {
			path: 'chaodaiDetail',
			component: chaodaiDetail
		}, {
			path: 'chaodaiAdd',
			component: chaodaiAdd
		}
		, {
			path: 'zhutiList',
			component: zhutiList
		}, {
			path: 'zhutiDetail',
			component: zhutiDetail
		}, {
			path: 'zhutiAdd',
			component: zhutiAdd
		}
		, {
			path: 'shicixinxiList',
			component: shicixinxiList
		}, {
			path: 'shicixinxiDetail',
			component: shicixinxiDetail
		}, {
			path: 'shicixinxiAdd',
			component: shicixinxiAdd
		}
        , {
            path: 'storeupList',
            component: storeupList
        }
		, {
			path: 'xuexiziyuanList',
			component: xuexiziyuanList
		}, {
			path: 'xuexiziyuanDetail',
			component: xuexiziyuanDetail
		}, {
			path: 'xuexiziyuanAdd',
			component: xuexiziyuanAdd
		}
		, {
			path: 'xuexichengguoList',
			component: xuexichengguoList
		}, {
			path: 'xuexichengguoDetail',
			component: xuexichengguoDetail
		}, {
			path: 'xuexichengguoAdd',
			component: xuexichengguoAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
