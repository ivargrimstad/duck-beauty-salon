package ducks.salon.engine;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Keeps view engines from committing the servlet response.
 *
 * <p>Krazo writes the page into the Jakarta REST entity stream, and Jersey sends the status line
 * when that stream is first written. The Thymeleaf engine calls {@code flushBuffer()} when it is
 * done, which Krazo's response wrapper passes on to the real servlet response: that commits it
 * with status 200 before Jersey has set a 404 or 400. Here, {@code flushBuffer()} only flushes
 * what the engine wrote, into Jersey's stream, so the status set by the controller survives.</p>
 */
class UncommittedResponse extends HttpServletResponseWrapper {

    private PrintWriter writer;
    private ServletOutputStream stream;

    UncommittedResponse(HttpServletResponse response) {
        super(response);
    }

    @Override
    public PrintWriter getWriter() throws IOException {
        writer = super.getWriter();
        return writer;
    }

    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        stream = super.getOutputStream();
        return stream;
    }

    @Override
    public void flushBuffer() throws IOException {
        if (writer != null) {
            writer.flush();
        } else if (stream != null) {
            stream.flush();
        }
    }
}
