
//先创建一个数据类型
data class Task(
    val id: Int,
    val title: String,
    var isDone: Boolean = false,
    )
//在初始化一个可改变的列表
private val taskList = mutableListOf<Task>()
//创建一个计数器,
private var nextId = 1
//添加任务的函数(增)
fun addTask(title: String){
    val task = Task(id = nextId,title = title,)
    //把数据放到空列表里
    taskList.add(task)
    println("✅已添加任务:[$nextId]$title")
    nextId++
}
//查看所有任务函数(查)
fun listTask(){
    if (taskList.isEmpty()){
        println("暂无任务，请先添加任务！")
        return
    }
    println("=====任务列表======")
    taskList.forEach{ it ->
        val status = if (it.isDone)"✅" else "⬜"
        println(" $status [${it.id}] ${it.title} ")

    }
    println("========================\n")
}
//定义一个用于标记任务是否已经完成的函数
fun maskDone(taskId: Int){
    val task = taskList.find { it.id == taskId }
    task?.let {
        it.isDone = true
        println("任务[${it.id}] ${it.title}已完成")
    } ?: run {
        println("未找到数字为${taskId}的任务")
    }


}
//定义删除任务的函数
fun deleteTask(task: Int){
    val remove = taskList.removeAll { it.id == task }
    if (remove) println("已删除$task") else println("找不到id为${task}的任务")
}
fun main(){
    val welcomeMsg = "欢迎试用kotlin 待办事项控制台"
    println("===================================")
    println(welcomeMsg)
    println("===================================")
    var running : Boolean = true
    while(running){
        println("""
            |
            |请选择数字操作：
            | 1.查看任务
            | 2.添加任务 
            | 3.标记任务完成
            | 4.删除任务
            | 5.退出
            |       
            """.trimMargin("|"))
        println("输入数字:")
        val input: String = readln()
        when(input){
            "1" -> listTask()
            "2" -> {
                println("请输入任务标题")
                val title = readln()
                if (title.isNotBlank()) addTask(title) else println("任务标题不能为空")
            }
            "3" -> {
                println("请输入要标记完成的任务 ID：")
                val idStr = readln()
                val taskid = idStr.toIntOrNull()
                if(taskid != null) maskDone(taskid) else println("请输入有效数字ID")
            }
            "4" -> {
                print("请输入要删除的任务数字id:")
                val idStr = readln()
                val taskID = idStr.toIntOrNull()
                if (taskID!= null) deleteTask(taskID) else println("找不到要删除的ID")
            }
            "5" -> {
                println("程序退出，再见！")
                running = false
            }
            else -> println("无效选项，请输入1-5的数字id")

        }



    }

}