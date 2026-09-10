[Report generated with help of AI, we answered all of the things on our own]
This is the file that descirbes what we did in our second week:
-learned basic Linux commands
-navigated through the Linux filesystem
-created folders and copied files
-learned about file permissions and ownership
-used sudo to run commands as root
-copied the SSH authentication log
-changed file ownership using chown
-read and explored the SSH log
-renamed auth.log to lab.txt
-used scp to copy the file from Raspberry Pi to our laptops

Interesting command: sudo -s to make yourself into superuser

1. Print the Current Directory
We used pwd to check our current directory.

2. Create a Subdirectory
We created a directory called "lab" inside our home directory using mkdir.

3. Copy the SSH Log File
We tried to copy /var/log/auth.log to our lab directory. At first we got a "Permission denied" error because our user did not have permission to access the file. We then used sudo to copy the file with root privileges.

4. Check File Size
We used ls -l to check the copied file. We could see its size, permissions, owner and group. The file was owned by root because we had copied it using sudo.

5. Read the File
We tried to read auth.log but got a "Permission denied" error. The file was owned by root and our user did not have read permission.

6. Change File Ownership
We used sudo chown to change the owner of auth.log from root to our user.

7. Verify Ownership
We used ls -l again and confirmed that the owner had changed from root to our username.

8. Read the File Again
We used cat to read auth.log again. This time we could see its contents because our user owned the file.

9. Explain Why You Can Read It
We could read the file because after changing its ownership, our user was the owner and had read permission.

10. Explore Other Information in the File
We explored the authentication log and found information about SSH sessions and sudo activity, including timestamps, usernames and commands executed with sudo.

11. Copy the File to Your Laptop
We renamed auth.log to lab.txt using mv. Then we used scp from our laptop to copy lab.txt from the Raspberry Pi to our laptop.