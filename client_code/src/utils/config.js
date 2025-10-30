const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '新闻资讯管理',
					icon: '',
					child:[

						{
							name:'新闻资讯',
                            url:'/index/newsList'

						},
					]
				},
				{
					name: '诗词信息管理',
					icon: '',
					child:[

						{
							name:'诗词信息',
                            url:'/index/shicixinxiList'

						},
					]
				},
				{
					name: '论坛交流',
					icon: '',
					child:[

						{
							name:'互动交流',
                            url:'/index/forumList'

						},
					]
				},
				{
					name: '学习资源管理',
					icon: '',
					child:[

						{
							name:'学习资源',
                            url:'/index/xuexiziyuanList'

						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `基于SpringBoot的诗词文化交流平台设计`
        } 
    }
}
export default config
