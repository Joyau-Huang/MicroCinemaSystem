// 员工管理
import request from '@/utils/request.js'
export const getEmpListService = (queryData) => {
    return request.post('/admin/emp/list', queryData)
}
// 删除一条记录
export const deleteSingleEmpService = (id) => {
    return request.delete('/admin/emp/' + id)
}

// 将一个员工设为当前所在影厅的管理员
export const ModifyAdminService = (obj) => {
    return request.post('/admin/emp/modifyAdmin', obj)
}

// 修改员工基本信息
export const modifyEmployeeInfoService = (obj) => {
    return request.post('/admin/emp/modifyBaseInfo', obj)
}

// 切换员工请假状态
export const toggleEmpStatusService = (id) => {
    return request.get('admin/emp/toggleStatus', {
        params: {
            id
        }
    })
}

// 新增员工
export const addNewEmpService = (obj) => {
    return request.post('admin/emp/add', obj)
}

// 查询某个影厅对应的管理员的id
export const judgeIsAnminService = (movieHall) => {
    return request.get('/admin/movieHall/getAdminId', {
        params: {
            movieHall
        }
    })
}
