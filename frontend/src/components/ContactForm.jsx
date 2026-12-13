import { useState } from "react";
import Button from "./Button";
import "./ContactForm.css";
import { submitSupportRequest } from "../services/supportService";

export default function ContactForm() {
    const [name, setName] = useState("");
    const [email, setEmail] = useState("");
    const [topic, setTopic] = useState("");
    const [message, setMessage] = useState("");
    const [messageStatus, setMessageStatus] = useState("");

    // Validate and submit the support request
    async function handleSubmit(event) {
        event.preventDefault();

        if (!name.trim()) {
            setMessageStatus("Please enter your name.");
            return;
        }

        if (!email.trim()) {
            setMessageStatus("Please enter your email.");
            return;
        }

        if (!topic) {
            setMessageStatus("Please select a topic.");
            return;
        }

        if (!message.trim()) {
            setMessageStatus("Please enter a message.");
            return;
        }

        const request = {
            name: name.trim(),
            email: email.trim(),
            topic: topic,
            message: message.trim()
        };

        try {
            const response = await submitSupportRequest(request);

            setMessageStatus(response.data.message);

            setName("");
            setEmail("");
            setTopic("");
            setMessage("");
        } catch {
            setMessageStatus("Unable to submit your request. Please try again.");
        }
    }

    return (
        <div className="contact-form">
            <h3>Get Support</h3>
            <p>Need more help with your wellness journey? Send us a message.</p>

            <form onSubmit={handleSubmit}>
                <label>
                    Name
                    <input
                        type="text"
                        value={name}
                        maxLength={255}
                        onChange={(event) => setName(event.target.value)}
                    />
                    <br /><br />
                </label>

                <label>
                    Email
                    <input
                        type="email"
                        value={email}
                        maxLength={255}
                        onChange={(event) => setEmail(event.target.value)}
                    />
                    <br /><br />
                </label>

                <label>
                    What do you need help with? <br />
                    <select
                        value={topic}
                        onChange={(event) => setTopic(event.target.value)}
                    >
                        <option value="">Select a topic</option>
                        <option value="sleep">Sleep Better</option>
                        <option value="stress">Reduce Stress</option>
                        <option value="energy">Boost Energy</option>
                        <option value="strength">Build Strength</option>
                        <option value="digestion">Improve Digestion</option>
                    </select>
                </label>
                <br /><br />

                <label>
                    Message <br />
                    <textarea
                        value={message}
                        onChange={(event) => setMessage(event.target.value)}
                        maxLength={500}
                    />
                </label>
                <br />

                {messageStatus && <p>{messageStatus}</p>}

                <Button
                    text="Send Request"
                    type="submit"
                />
            </form>
        </div>
    );
}