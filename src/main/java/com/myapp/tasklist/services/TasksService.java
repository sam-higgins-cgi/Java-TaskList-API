package com.myapp.tasklist.services;

import static com.myapp.tasklist.utils.DatabaseUtils.where;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.myapp.tasklist.models.Tasks;
import com.myapp.tasklist.utils.DatabaseOps;

@Service
public class TasksService {

    private final JdbcTemplate jdbc;

    public TasksService(JdbcTemplate jbdc) {
        this.jdbc = jbdc;
    }

    private static final RowMapper<Tasks> mapper = (rs, rowNum) -> new Tasks(
        rs.getInt(Tasks.ID),
        rs.getString(Tasks.TITLE),
        rs.getBoolean(Tasks.IS_DONE),
        rs.getTimestamp(Tasks.DATE_ADDED),
        rs.getTimestamp(Tasks.DATE_DONE)
    );

    private List<Tasks> getTaskList(String whereClause) {

        String query = String.format("SELECT * FROM tasks WHERE %s", whereClause);

        System.out.println("Executing query: " + query);
        
        return jdbc.query(query, mapper);
    }

    public List<Tasks> getAllTaskList() {
        return getTaskList(where("1", DatabaseOps.EQUALS, 1));
    }

    public List<Tasks> getToDoTaskList() {
        return getTaskList(where(Tasks.IS_DONE, DatabaseOps.EQUALS, false));
    }
    
    public List<Tasks> getDoneTaskList() {
        return getTaskList(where(Tasks.IS_DONE, DatabaseOps.EQUALS, true));
    }

    public Tasks getTaskById(int id) {
        return getTaskList(where(Tasks.ID, DatabaseOps.EQUALS, id)).get(0);
    }

    public void setNewTask(Tasks dto) {

        String query = String.format("INSERT INTO tasks ( %s ) VALUES ( ? )", Tasks.TITLE);
        
        jdbc.update(query, dto.title());
    }

    public void setTaskDone(Tasks task) {

        String query = String.format("UPDATE tasks SET %s = true, %s = CURRENT_TIMESTAMP() WHERE %s = ?", Tasks.IS_DONE, Tasks.DATE_DONE, Tasks.ID);

        jdbc.update(query, String.valueOf(task.id()));
    }
        
}
